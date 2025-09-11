package com.ai.framework.core;

import java.time.Duration;

/**
 * Exception thrown when rate limits are exceeded
 */
public class RateLimitException extends AIException {
    
    private final Duration retryAfter;
    private final Integer remaining;
    private final Integer limit;
    
    public RateLimitException(String message, Duration retryAfter) {
        super(message);
        this.retryAfter = retryAfter;
        this.remaining = null;
        this.limit = null;
    }
    
    public RateLimitException(String message, Duration retryAfter, Integer remaining, Integer limit) {
        super(message);
        this.retryAfter = retryAfter;
        this.remaining = remaining;
        this.limit = limit;
    }
    
    public Duration getRetryAfter() { return retryAfter; }
    public Integer getRemaining() { return remaining; }
    public Integer getLimit() { return limit; }
}