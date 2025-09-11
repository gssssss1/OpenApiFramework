package com.ai.framework.config;

import java.time.Duration;

/**
 * Configuration for retry behavior
 */
public class RetryConfig {
    
    private int maxAttempts = 3;
    private Duration initialDelay = Duration.ofMillis(100);
    private Duration maxDelay = Duration.ofSeconds(10);
    private double backoffMultiplier = 2.0;
    private boolean retryOnTimeout = true;
    private boolean retryOnRateLimit = true;
    
    public RetryConfig() {}
    
    // Getters and setters
    public int getMaxAttempts() { return maxAttempts; }
    public void setMaxAttempts(int maxAttempts) { this.maxAttempts = maxAttempts; }
    
    public Duration getInitialDelay() { return initialDelay; }
    public void setInitialDelay(Duration initialDelay) { this.initialDelay = initialDelay; }
    
    public Duration getMaxDelay() { return maxDelay; }
    public void setMaxDelay(Duration maxDelay) { this.maxDelay = maxDelay; }
    
    public double getBackoffMultiplier() { return backoffMultiplier; }
    public void setBackoffMultiplier(double backoffMultiplier) { this.backoffMultiplier = backoffMultiplier; }
    
    public boolean isRetryOnTimeout() { return retryOnTimeout; }
    public void setRetryOnTimeout(boolean retryOnTimeout) { this.retryOnTimeout = retryOnTimeout; }
    
    public boolean isRetryOnRateLimit() { return retryOnRateLimit; }
    public void setRetryOnRateLimit(boolean retryOnRateLimit) { this.retryOnRateLimit = retryOnRateLimit; }
}