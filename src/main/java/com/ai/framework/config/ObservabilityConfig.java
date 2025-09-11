package com.ai.framework.config;

/**
 * Configuration for observability features
 */
public class ObservabilityConfig {
    
    private boolean metricsEnabled = true;
    private boolean tracingEnabled = true;
    private boolean loggingEnabled = true;
    private String metricsPrefix = "ai.framework";
    private String tracingServiceName = "ai-framework";
    
    public ObservabilityConfig() {}
    
    // Getters and setters
    public boolean isMetricsEnabled() { return metricsEnabled; }
    public void setMetricsEnabled(boolean metricsEnabled) { this.metricsEnabled = metricsEnabled; }
    
    public boolean isTracingEnabled() { return tracingEnabled; }
    public void setTracingEnabled(boolean tracingEnabled) { this.tracingEnabled = tracingEnabled; }
    
    public boolean isLoggingEnabled() { return loggingEnabled; }
    public void setLoggingEnabled(boolean loggingEnabled) { this.loggingEnabled = loggingEnabled; }
    
    public String getMetricsPrefix() { return metricsPrefix; }
    public void setMetricsPrefix(String metricsPrefix) { this.metricsPrefix = metricsPrefix; }
    
    public String getTracingServiceName() { return tracingServiceName; }
    public void setTracingServiceName(String tracingServiceName) { this.tracingServiceName = tracingServiceName; }
}