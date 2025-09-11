package com.ai.framework.interceptors;

import com.ai.framework.transport.TransportRequest;
import com.ai.framework.transport.TransportResponse;
import java.util.concurrent.CompletableFuture;

/**
 * Chain of interceptors for processing requests
 */
public interface InterceptorChain {
    
    /**
     * Get the current request
     */
    TransportRequest getRequest();
    
    /**
     * Proceed with the next interceptor in the chain
     */
    CompletableFuture<TransportResponse> proceed(TransportRequest request);
    
    /**
     * Get metadata associated with this chain
     */
    Object getMetadata(String key);
    
    /**
     * Set metadata for this chain
     */
    void setMetadata(String key, Object value);
}