package com.ai.framework.core;

/**
 * Exception thrown when requests timeout
 */
public class TimeoutException extends AIException {
    
    public TimeoutException(String message) {
        super(message);
    }
    
    public TimeoutException(String message, Throwable cause) {
        super(message, cause);
    }
}