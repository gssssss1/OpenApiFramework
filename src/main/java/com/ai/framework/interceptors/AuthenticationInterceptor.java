package com.ai.framework.interceptors;

import com.ai.framework.transport.TransportRequest;
import com.ai.framework.transport.TransportResponse;
import com.ai.framework.config.CredentialsProvider;
import java.util.concurrent.CompletableFuture;

/**
 * Interceptor that adds authentication headers to requests
 */
public class AuthenticationInterceptor implements Interceptor {
    
    private final CredentialsProvider credentialsProvider;
    
    public AuthenticationInterceptor(CredentialsProvider credentialsProvider) {
        this.credentialsProvider = credentialsProvider;
    }
    
    @Override
    public CompletableFuture<TransportResponse> intercept(InterceptorChain chain) {
        TransportRequest request = chain.getRequest();
        
        // Add authentication headers
        TransportRequest authenticatedRequest = addAuthentication(request);
        
        return chain.proceed(authenticatedRequest);
    }
    
    private TransportRequest addAuthentication(TransportRequest request) {
        // Implementation would add authentication headers
        // This is a simplified version
        return request;
    }
    
    @Override
    public int getOrder() {
        return 100; // High priority for authentication
    }
}