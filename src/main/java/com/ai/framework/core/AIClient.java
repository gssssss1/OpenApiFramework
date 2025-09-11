package com.ai.framework.core;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;

/**
 * Main AI client facade that provides access to all AI capabilities
 * across different providers in a unified way
 */
public interface AIClient {
    
    /**
     * Get chat completion capability
     */
    ChatCompletionService chatCompletion();
    
    /**
     * Get text completion capability (legacy)
     */
    TextCompletionService textCompletion();
    
    /**
     * Get embeddings capability
     */
    EmbeddingsService embeddings();
    
    /**
     * Get image generation capability
     */
    ImageService images();
    
    /**
     * Get moderation capability
     */
    ModerationService moderation();
    
    /**
     * Get available models for this provider
     */
    CompletableFuture<ModelRegistry> getModels();
    
    /**
     * Get provider information
     */
    ProviderInfo getProviderInfo();
    
    /**
     * Close the client and release resources
     */
    void close();
}