package com.ai.framework.core;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;

/**
 * Service for text completion (legacy models)
 */
public interface TextCompletionService {
    
    /**
     * Create a text completion
     */
    CompletableFuture<TextCompletionResponse> createCompletion(TextCompletionRequest request);
    
    /**
     * Create a streaming text completion
     */
    Flow.Publisher<TextCompletionChunk> createStreamingCompletion(TextCompletionRequest request);
    
    /**
     * Validate if the request is supported by this service
     */
    boolean supports(TextCompletionRequest request);
}