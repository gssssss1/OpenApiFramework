package com.ai.framework.interceptors;

import com.ai.framework.transport.TransportRequest;
import com.ai.framework.transport.TransportResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.concurrent.CompletableFuture;

/**
 * Interceptor that logs requests and responses
 */
public class LoggingInterceptor implements Interceptor {
    
    private static final Logger logger = LoggerFactory.getLogger(LoggingInterceptor.class);
    
    private final boolean logRequestBody;
    private final boolean logResponseBody;
    
    public LoggingInterceptor() {
        this(false, false);
    }
    
    public LoggingInterceptor(boolean logRequestBody, boolean logResponseBody) {
        this.logRequestBody = logRequestBody;
        this.logResponseBody = logResponseBody;
    }
    
    @Override
    public CompletableFuture<TransportResponse> intercept(InterceptorChain chain) {
        TransportRequest request = chain.getRequest();
        
        // Log request
        logger.debug("Making request: {} {}", request.getMethod(), request.getUri());
        if (logRequestBody && request.getBody() != null) {
            logger.debug("Request body: {}", new String(request.getBody()));
        }
        
        long startTime = System.currentTimeMillis();
        
        return chain.proceed(request)
            .whenComplete((response, throwable) -> {
                long duration = System.currentTimeMillis() - startTime;
                
                if (throwable != null) {
                    logger.error("Request failed after {}ms: {}", duration, throwable.getMessage());
                } else {
                    logger.debug("Request completed in {}ms with status {}", 
                               duration, response.getStatusCode());
                    
                    if (logResponseBody) {
                        logger.debug("Response body: {}", response.getBodyAsString());
                    }
                }
            });
    }
    
    @Override
    public int getOrder() {
        return 1000; // Execute last for complete logging
    }
}