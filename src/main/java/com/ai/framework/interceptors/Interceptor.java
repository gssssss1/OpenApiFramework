package com.ai.framework.interceptors;

import com.ai.framework.transport.TransportRequest;
import com.ai.framework.transport.TransportResponse;
import java.util.concurrent.CompletableFuture;

/**
 * Interceptor for request/response processing in the middleware pipeline
 */
public interface Interceptor {
    
    /**
     * Intercept a request and potentially modify it
     */
    CompletableFuture<TransportResponse> intercept(InterceptorChain chain);
    
    /**
     * Get the order of this interceptor in the chain (lower = executed first)
     */
    default int getOrder() {
        return 0;
    }
}