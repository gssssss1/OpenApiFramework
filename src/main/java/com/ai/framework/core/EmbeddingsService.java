package com.ai.framework.core;

import java.util.concurrent.CompletableFuture;

/**
 * Service for generating embeddings
 */
public interface EmbeddingsService {
    
    /**
     * Create embeddings for input text
     */
    CompletableFuture<EmbeddingsResponse> createEmbeddings(EmbeddingsRequest request);
    
    /**
     * Validate if the request is supported by this service
     */
    boolean supports(EmbeddingsRequest request);
}