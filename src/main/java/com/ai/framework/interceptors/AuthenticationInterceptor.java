package com.ai.framework.interceptors;

import com.ai.framework.transport.TransportRequest;
import com.ai.framework.transport.TransportResponse;
import com.ai.framework.transport.SimpleTransportRequest;
import com.ai.framework.config.CredentialsProvider;
import java.util.concurrent.CompletableFuture;
import java.util.Map;
import java.util.HashMap;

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
        
        TransportRequest authenticatedRequest = addAuthentication(request);
        
        return chain.proceed(authenticatedRequest);
    }
    
    private TransportRequest addAuthentication(TransportRequest request) {
        Map<String, String> headers = new HashMap<>(request.getHeaders());
        
        // Custom headers always take precedence
        Map<String, String> customHeaders = credentialsProvider.getAuthHeaders();
        if (customHeaders != null && !customHeaders.isEmpty()) {
            headers.putAll(customHeaders);
        }
        
        boolean hasAuthHeader = headers.keySet().stream()
            .anyMatch(name -> "authorization".equalsIgnoreCase(name));
        
        // Bearer token has highest priority
        if (!hasAuthHeader) {
            hasAuthHeader = credentialsProvider.getBearerToken()
                .map(String::trim)
                .filter(token -> !token.isEmpty())
                .map(token -> {
                    headers.put("Authorization", "Bearer " + token);
                    return true;
                })
                .orElse(false);
        }
        
        if (!hasAuthHeader) {
            credentialsProvider.getApiKey()
                .map(String::trim)
                .filter(key -> !key.isEmpty())
                .ifPresent(key -> {
                    headers.put("Authorization", "Bearer " + key);
                    headers.putIfAbsent("api-key", key);
                });
        }
        
        return SimpleTransportRequest.builder()
            .method(request.getMethod())
            .uri(request.getUri())
            .headers(headers)
            .body(request.getBody())
            .build();
    }
    
    @Override
    public int getOrder() {
        return 100;
    }
}