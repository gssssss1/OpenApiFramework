package com.ai.framework.core;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;

/**
 * Service for chat-based AI interactions
 */
public interface ChatCompletionService {
    
    /**
     * Create a chat completion synchronously
     */
    CompletableFuture<ChatCompletionResponse> createCompletion(ChatCompletionRequest request);
    
    /**
     * Create a streaming chat completion
     */
    Flow.Publisher<ChatCompletionChunk> createStreamingCompletion(ChatCompletionRequest request);
    
    /**
     * Validate if the request is supported by this service
     */
    boolean supports(ChatCompletionRequest request);
}