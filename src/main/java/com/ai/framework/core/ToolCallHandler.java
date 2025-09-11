package com.ai.framework.core;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * Enhanced chat completion service that handles tool calls
 */
public class ToolCallHandler {
    
    private final ChatCompletionService chatService;
    private final ToolExecutor toolExecutor;
    
    public ToolCallHandler(ChatCompletionService chatService, ToolExecutor toolExecutor) {
        this.chatService = chatService;
        this.toolExecutor = toolExecutor;
    }
    
    /**
     * Send a chat request with tools and handle tool calls automatically
     */
    public CompletableFuture<ChatCompletionResponse> chatWithTools(ChatCompletionRequest request) {
        return chatService.createCompletion(request)
            .thenCompose(response -> {
                // Check if the response contains tool calls
                if (hasToolCalls(response)) {
                    return handleToolCalls(request, response);
                } else {
                    return CompletableFuture.completedFuture(response);
                }
            });
    }
    
    /**
     * Handle tool calls and continue the conversation
     */
    private CompletableFuture<ChatCompletionResponse> handleToolCalls(
            ChatCompletionRequest originalRequest, ChatCompletionResponse response) {
        
        List<ToolCall> toolCalls = getToolCalls(response);
        
        // Execute tool calls - respect parallel_tool_calls flag
        List<CompletableFuture<ToolMessage>> toolResults;
        
        if (originalRequest.getParallelToolCalls() != null && !originalRequest.getParallelToolCalls()) {
            // Execute sequentially if parallel is disabled
            toolResults = new java.util.ArrayList<>();
            CompletableFuture<ToolMessage> sequential = CompletableFuture.completedFuture(null);
            
            for (ToolCall toolCall : toolCalls) {
                sequential = sequential.thenCompose(prev -> executeToolCall(toolCall));
                toolResults.add(sequential);
            }
        } else {
            // Execute in parallel (default behavior)
            toolResults = toolCalls.stream()
                .map(this::executeToolCall)
                .collect(Collectors.toList());
        }
        
        // Wait for all tool executions to complete
        CompletableFuture<List<ToolMessage>> allResults = CompletableFuture.allOf(
            toolResults.toArray(new CompletableFuture[0]))
            .thenApply(v -> toolResults.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList()));
        
        return allResults.thenCompose(results -> {
            // Create a new request with the original messages plus tool results
            ChatCompletionRequest followUpRequest = new ChatCompletionRequest(
                originalRequest.getModel(), 
                buildConversationWithToolResults(originalRequest, response, results)
            );
            
            // Copy all relevant settings from original request
            followUpRequest.setMaxTokens(originalRequest.getMaxTokens());
            followUpRequest.setTemperature(originalRequest.getTemperature());
            followUpRequest.setTopP(originalRequest.getTopP());
            followUpRequest.setN(originalRequest.getN());
            followUpRequest.setStop(originalRequest.getStop());
            followUpRequest.setStream(originalRequest.getStream());
            followUpRequest.setUser(originalRequest.getUser());
            followUpRequest.setTools(originalRequest.getTools());
            followUpRequest.setToolChoice(originalRequest.getToolChoice());
            followUpRequest.setParallelToolCalls(originalRequest.getParallelToolCalls());
            followUpRequest.setProviderExtras(originalRequest.getProviderExtras());
            
            // Send follow-up request to get final response
            return chatService.createCompletion(followUpRequest);
        });
    }
    
    /**
     * Execute a single tool call
     */
    private CompletableFuture<ToolMessage> executeToolCall(ToolCall toolCall) {
        return toolExecutor.execute(toolCall)
            .thenApply(result -> new ToolMessage(toolCall.getId(), result))
            .exceptionally(throwable -> 
                new ToolMessage(toolCall.getId(), "Error: " + throwable.getMessage()));
    }
    
    /**
     * Check if response contains tool calls
     */
    private boolean hasToolCalls(ChatCompletionResponse response) {
        return response.getChoices() != null && 
               !response.getChoices().isEmpty() &&
               response.getChoices().get(0).getMessage().getToolCalls() != null &&
               !response.getChoices().get(0).getMessage().getToolCalls().isEmpty();
    }
    
    /**
     * Extract tool calls from response
     */
    private List<ToolCall> getToolCalls(ChatCompletionResponse response) {
        return response.getChoices().get(0).getMessage().getToolCalls();
    }
    
    /**
     * Build conversation history including tool results
     */
    private List<Message> buildConversationWithToolResults(
            ChatCompletionRequest originalRequest, 
            ChatCompletionResponse response, 
            List<ToolMessage> toolResults) {
        
        List<Message> messages = new java.util.ArrayList<>(originalRequest.getMessages());
        
        // Add the assistant's message with tool calls
        messages.add(response.getChoices().get(0).getMessage());
        
        // Add tool results
        messages.addAll(toolResults);
        
        return messages;
    }
}