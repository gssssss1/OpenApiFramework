package com.ai.framework.core;

/**
 * Base exception for all AI framework related errors
 */
public class AIException extends Exception {
    
    private final String errorCode;
    private final Object errorDetails;
    
    public AIException(String message) {
        super(message);
        this.errorCode = null;
        this.errorDetails = null;
    }
    
    public AIException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = null;
        this.errorDetails = null;
    }
    
    public AIException(String message, String errorCode, Object errorDetails) {
        super(message);
        this.errorCode = errorCode;
        this.errorDetails = errorDetails;
    }
    
    public AIException(String message, String errorCode, Object errorDetails, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.errorDetails = errorDetails;
    }
    
    public String getErrorCode() { return errorCode; }
    public Object getErrorDetails() { return errorDetails; }
}