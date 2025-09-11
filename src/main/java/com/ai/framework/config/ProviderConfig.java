package com.ai.framework.config;

import java.net.URI;
import java.util.Map;

/**
 * Configuration for a specific AI provider
 */
public interface ProviderConfig {
    
    /**
     * Get the provider name
     */
    String getProviderName();
    
    /**
     * Get the base URL for the provider
     */
    URI getBaseUrl();
    
    /**
     * Get the credentials provider
     */
    CredentialsProvider getCredentialsProvider();
    
    /**
     * Get provider-specific properties
     */
    Map<String, Object> getProperties();
    
    /**
     * Get default model for this provider
     */
    String getDefaultModel();
    
    /**
     * Check if this provider supports streaming
     */
    boolean supportsStreaming();
    
    /**
     * Get provider-specific HTTP headers
     */
    Map<String, String> getDefaultHeaders();
}