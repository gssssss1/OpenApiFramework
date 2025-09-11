package com.ai.framework.transport;

import java.util.Map;

/**
 * Represents an HTTP response in the transport layer
 */
public interface TransportResponse {
    
    /**
     * Get the HTTP status code
     */
    int getStatusCode();
    
    /**
     * Get response headers
     */
    Map<String, String> getHeaders();
    
    /**
     * Get response body
     */
    byte[] getBody();
    
    /**
     * Get the response as a string
     */
    String getBodyAsString();
    
    /**
     * Check if the response is successful (2xx)
     */
    boolean isSuccessful();
}