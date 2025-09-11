package com.ai.framework.transport;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;

/**
 * Transport layer abstraction for HTTP communications
 */
public interface TransportClient extends AutoCloseable {
    
    /**
     * Execute a synchronous request
     */
    CompletableFuture<TransportResponse> execute(TransportRequest request);
    
    /**
     * Execute a streaming request
     */
    Flow.Publisher<TransportChunk> executeStream(TransportRequest request);
    
    /**
     * Get transport configuration
     */
    TransportConfig getConfig();
}