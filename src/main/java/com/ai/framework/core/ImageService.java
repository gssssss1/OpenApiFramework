package com.ai.framework.core;

import java.util.concurrent.CompletableFuture;

/**
 * Service for image generation and manipulation
 */
public interface ImageService {
    
    /**
     * Generate images from text prompts
     */
    CompletableFuture<ImageGenerationResponse> generateImage(ImageGenerationRequest request);
    
    /**
     * Edit an existing image
     */
    CompletableFuture<ImageEditResponse> editImage(ImageEditRequest request);
    
    /**
     * Create variations of an image
     */
    CompletableFuture<ImageVariationResponse> createVariation(ImageVariationRequest request);
    
    /**
     * Validate if the request is supported by this service
     */
    boolean supports(Object request);
}