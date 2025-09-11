package com.ai.framework.config;

import java.util.Map;
import java.util.HashMap;

/**
 * Default implementation of FrameworkConfig
 */
public class DefaultFrameworkConfig implements FrameworkConfig {
    
    private String defaultProvider = "openai";
    private Map<String, ProviderConfig> providerConfigs = new HashMap<>();
    private TransportConfig transportConfig = new TransportConfig();
    private RetryConfig retryConfig = new RetryConfig();
    private RateLimitConfig rateLimitConfig = new RateLimitConfig();
    private ObservabilityConfig observabilityConfig = new ObservabilityConfig();
    
    public DefaultFrameworkConfig() {}
    
    @Override
    public String getDefaultProvider() { return defaultProvider; }
    
    @Override
    public Map<String, ProviderConfig> getProviderConfigs() { return providerConfigs; }
    
    @Override
    public TransportConfig getTransportConfig() { return transportConfig; }
    
    @Override
    public RetryConfig getRetryConfig() { return retryConfig; }
    
    @Override
    public RateLimitConfig getRateLimitConfig() { return rateLimitConfig; }
    
    @Override
    public ObservabilityConfig getObservabilityConfig() { return observabilityConfig; }
    
    @Override
    public boolean isMetricsEnabled() { return observabilityConfig.isMetricsEnabled(); }
    
    @Override
    public boolean isTracingEnabled() { return observabilityConfig.isTracingEnabled(); }
    
    // Setters for configuration
    public void setDefaultProvider(String defaultProvider) { this.defaultProvider = defaultProvider; }
    public void setTransportConfig(TransportConfig transportConfig) { this.transportConfig = transportConfig; }
    public void setRetryConfig(RetryConfig retryConfig) { this.retryConfig = retryConfig; }
    public void setRateLimitConfig(RateLimitConfig rateLimitConfig) { this.rateLimitConfig = rateLimitConfig; }
    public void setObservabilityConfig(ObservabilityConfig observabilityConfig) { 
        this.observabilityConfig = observabilityConfig; 
    }
}