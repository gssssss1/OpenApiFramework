package com.ai.framework.core;

import java.util.concurrent.CompletableFuture;

/**
 * Service for content moderation
 */
public interface ModerationService {
    
    /**
     * Moderate content for policy violations
     */
    CompletableFuture<ModerationResponse> moderateContent(ModerationRequest request);
    
    /**
     * Validate if the request is supported by this service
     */
    boolean supports(ModerationRequest request);
}