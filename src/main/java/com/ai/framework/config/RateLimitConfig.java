package com.ai.framework.config;

import java.time.Duration;

/**
 * Configuration for rate limiting
 */
public class RateLimitConfig {
    
    private int maxRequestsPerMinute = 60;
    private Duration timeWindow = Duration.ofMinutes(1);
    private boolean enabled = true;
    
    public RateLimitConfig() {}
    
    public RateLimitConfig(int maxRequestsPerMinute) {
        this.maxRequestsPerMinute = maxRequestsPerMinute;
    }
    
    // Getters and setters
    public int getMaxRequestsPerMinute() { return maxRequestsPerMinute; }
    public void setMaxRequestsPerMinute(int maxRequestsPerMinute) { 
        this.maxRequestsPerMinute = maxRequestsPerMinute; 
    }
    
    public Duration getTimeWindow() { return timeWindow; }
    public void setTimeWindow(Duration timeWindow) { this.timeWindow = timeWindow; }
    
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}