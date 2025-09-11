package com.ai.framework.config;

import java.util.Optional;

/**
 * Provider for authentication credentials
 */
public interface CredentialsProvider {
    
    /**
     * Get the API key for authentication
     */
    Optional<String> getApiKey();
    
    /**
     * Get bearer token for authentication
     */
    Optional<String> getBearerToken();
    
    /**
     * Get custom authentication headers
     */
    java.util.Map<String, String> getAuthHeaders();
    
    /**
     * Refresh credentials if they're about to expire
     */
    void refreshCredentials();
}