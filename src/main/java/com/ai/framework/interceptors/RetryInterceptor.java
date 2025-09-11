package com.ai.framework.interceptors;

import com.ai.framework.transport.TransportRequest;
import com.ai.framework.transport.TransportResponse;
import io.github.resilience4j.retry.Retry;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * Interceptor that handles retries using Resilience4j
 */
public class RetryInterceptor implements Interceptor {
    
    private final Retry retry;
    
    public RetryInterceptor(Retry retry) {
        this.retry = retry;
    }
    
    @Override
    public CompletableFuture<TransportResponse> intercept(InterceptorChain chain) {
        Supplier<CompletableFuture<TransportResponse>> retryableSupplier = 
            Retry.decorateSupplier(retry, () -> chain.proceed(chain.getRequest()));
        
        return retryableSupplier.get();
    }
    
    @Override
    public int getOrder() {
        return 200; // Execute after authentication but before actual call
    }
}