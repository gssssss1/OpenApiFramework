package com.ai.framework.interceptors;

import com.ai.framework.transport.TransportRequest;
import com.ai.framework.transport.TransportResponse;
import com.ai.framework.transport.TransportClient;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.CompletableFuture;

/**
 * Default implementation of interceptor chain
 */
public class DefaultInterceptorChain implements InterceptorChain {
    
    private final List<Interceptor> interceptors;
    private final TransportClient transportClient;
    private final TransportRequest originalRequest;
    private final Map<String, Object> metadata;
    private final int index;
    
    public DefaultInterceptorChain(List<Interceptor> interceptors, TransportClient transportClient, 
                                  TransportRequest request) {
        this(interceptors, transportClient, request, new HashMap<>(), 0);
    }
    
    private DefaultInterceptorChain(List<Interceptor> interceptors, TransportClient transportClient,
                                   TransportRequest request, Map<String, Object> metadata, int index) {
        this.interceptors = interceptors;
        this.transportClient = transportClient;
        this.originalRequest = request;
        this.metadata = metadata;
        this.index = index;
    }
    
    @Override
    public TransportRequest getRequest() {
        return originalRequest;
    }
    
    @Override
    public CompletableFuture<TransportResponse> proceed(TransportRequest request) {
        if (index >= interceptors.size()) {
            // No more interceptors, execute the actual request
            return transportClient.execute(request);
        }
        
        // Create next chain with incremented index
        DefaultInterceptorChain nextChain = new DefaultInterceptorChain(
            interceptors, transportClient, request, metadata, index + 1);
        
        // Execute current interceptor
        return interceptors.get(index).intercept(nextChain);
    }
    
    @Override
    public Object getMetadata(String key) {
        return metadata.get(key);
    }
    
    @Override
    public void setMetadata(String key, Object value) {
        metadata.put(key, value);
    }
}