package com.ai.framework.transport;

import java.net.URI;
import java.util.Map;

/**
 * Represents an HTTP request in the transport layer
 */
public interface TransportRequest {
    
    /**
     * Get the HTTP method
     */
    String getMethod();
    
    /**
     * Get the request URI
     */
    URI getUri();
    
    /**
     * Get request headers
     */
    Map<String, String> getHeaders();
    
    /**
     * Get request body
     */
    byte[] getBody();
    
    /**
     * Get request metadata
     */
    Map<String, Object> getMetadata();
}