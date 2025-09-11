package com.ai.framework.core;

/**
 * Exception thrown when there are provider-specific errors
 */
public class ProviderException extends AIException {
    
    private final String providerName;
    private final int httpStatusCode;
    
    public ProviderException(String message, String providerName, int httpStatusCode) {
        super(message);
        this.providerName = providerName;
        this.httpStatusCode = httpStatusCode;
    }
    
    public ProviderException(String message, String providerName, int httpStatusCode, Throwable cause) {
        super(message, cause);
        this.providerName = providerName;
        this.httpStatusCode = httpStatusCode;
    }
    
    public String getProviderName() { return providerName; }
    public int getHttpStatusCode() { return httpStatusCode; }
}