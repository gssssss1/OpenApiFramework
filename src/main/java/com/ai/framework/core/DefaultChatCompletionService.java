package com.ai.framework.core;

import com.ai.framework.transport.TransportRequest;
import com.ai.framework.transport.TransportResponse;
import com.ai.framework.transport.SimpleTransportRequest;
import com.ai.framework.interceptors.DefaultInterceptorChain;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;

import java.net.URI;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;
import java.util.Map;

/**
 * Default implementation of ChatCompletionService
 */
public class DefaultChatCompletionService implements ChatCompletionService {
    
    private final DefaultAIClient client;
    private final ObjectMapper objectMapper;
    
    public DefaultChatCompletionService(DefaultAIClient client) {
        this.client = client;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        this.objectMapper.setPropertyNamingStrategy(com.fasterxml.jackson.databind.PropertyNamingStrategies.SNAKE_CASE);
    }
    
    @Override
    public CompletableFuture<ChatCompletionResponse> createCompletion(ChatCompletionRequest request) {
        try {
            String requestBody = objectMapper.writeValueAsString(request);
            
            TransportRequest transportRequest = SimpleTransportRequest.builder()
                .method("POST")
                .uri(URI.create(client.getProviderInfo().getBaseUrl() + "/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody)
                .build();
            
            DefaultInterceptorChain chain = new DefaultInterceptorChain(
                client.getInterceptors(), client.getTransportClient(), transportRequest);
            
            return chain.proceed(transportRequest)
                .thenApply(response -> {
                    if (!response.isSuccessful()) {
                        throw new RuntimeException("Request failed: " + response.getStatusCode());
                    }
                    
                    try {
                        return objectMapper.readValue(response.getBodyAsString(), ChatCompletionResponse.class);
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to parse response", e);
                    }
                });
                
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }
    
    @Override
    public Flow.Publisher<ChatCompletionChunk> createStreamingCompletion(ChatCompletionRequest request) {
        // Set streaming flag
        request.setStream(true);
        
        // For now, return a simple publisher that delegates to non-streaming
        return subscriber -> {
            createCompletion(request).whenComplete((response, throwable) -> {
                if (throwable != null) {
                    subscriber.onError(throwable);
                } else {
                    // Convert response to chunk format
                    ChatCompletionChunk chunk = new ChatCompletionChunk();
                    chunk.setId(response.getId());
                    chunk.setModel(response.getModel());
                    chunk.setCreated(response.getCreated());
                    
                    subscriber.onNext(chunk);
                    subscriber.onComplete();
                }
            });
        };
    }
    
    @Override
    public boolean supports(ChatCompletionRequest request) {
        return request != null && request.getModel() != null;
    }
}