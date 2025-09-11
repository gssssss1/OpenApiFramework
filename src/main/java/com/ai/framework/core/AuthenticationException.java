package com.ai.framework.core;

/**
 * Exception thrown when authentication fails
 */
public class AuthenticationException extends AIException {
    
    public AuthenticationException(String message) {
        super(message);
    }
    
    public AuthenticationException(String message, Throwable cause) {
        super(message, cause);
    }
}