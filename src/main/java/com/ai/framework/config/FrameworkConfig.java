package com.ai.framework.config;

import java.time.Duration;
import java.util.Map;

/**
 * Main configuration for the AI framework
 */
public interface FrameworkConfig {
    
    /**
     * Get the default provider name
     */
    String getDefaultProvider();
    
    /**
     * Get provider-specific configurations
     */
    Map<String, ProviderConfig> getProviderConfigs();
    
    /**
     * Get transport configuration
     */
    TransportConfig getTransportConfig();
    
    /**
     * Get retry configuration
     */
    RetryConfig getRetryConfig();
    
    /**
     * Get rate limiting configuration
     */
    RateLimitConfig getRateLimitConfig();
    
    /**
     * Get observability configuration
     */
    ObservabilityConfig getObservabilityConfig();
    
    /**
     * Check if metrics are enabled
     */
    boolean isMetricsEnabled();
    
    /**
     * Check if tracing is enabled
     */
    boolean isTracingEnabled();
}