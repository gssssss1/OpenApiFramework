package com.ai.framework.transport;

import com.ai.framework.config.TransportConfig;
import com.ai.framework.core.AIException;

import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;
import java.net.URI;
import java.util.Map;

/**
 * HTTP transport client implementation using Java 11+ HttpClient
 */
public class HttpTransportClient implements TransportClient {
    
    private final HttpClient httpClient;
    private final com.ai.framework.config.TransportConfig config;
    
    public HttpTransportClient(com.ai.framework.config.TransportConfig config) {
        this.config = config;
        this.httpClient = HttpClient.newBuilder()
            .connectTimeout(config.getConnectTimeout())
            .version(config.isHttp2Enabled() ? HttpClient.Version.HTTP_2 : HttpClient.Version.HTTP_1_1)
            .build();
    }
    
    @Override
    public CompletableFuture<TransportResponse> execute(TransportRequest request) {
        try {
            HttpRequest httpRequest = buildHttpRequest(request);
            
            return httpClient.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofByteArray())
                .thenApply(response -> new HttpTransportResponse(
                    response.statusCode(),
                    response.headers().map(),
                    response.body()
                ));
        } catch (Exception e) {
            return CompletableFuture.failedFuture(new AIException("Transport error", e));
        }
    }
    
    @Override
    public Flow.Publisher<TransportChunk> executeStream(TransportRequest request) {
        // For now, return a simple implementation
        // In a real implementation, this would handle SSE parsing
        return subscriber -> {
            subscriber.onSubscribe(new Flow.Subscription() {
                @Override
                public void request(long n) {
                    // Simplified streaming implementation
                    execute(request).whenComplete((response, throwable) -> {
                        if (throwable != null) {
                            subscriber.onError(throwable);
                        } else {
                            subscriber.onNext(new SimpleTransportChunk(response.getBody(), true, false, null));
                            subscriber.onComplete();
                        }
                    });
                }
                
                @Override
                public void cancel() {
                    // Handle cancellation
                }
            });
        };
    }
    
    @Override
    public com.ai.framework.transport.TransportConfig getConfig() {
        // Convert from config TransportConfig to transport TransportConfig
        return new com.ai.framework.transport.TransportConfig() {
            @Override
            public java.time.Duration getConnectTimeout() { return config.getConnectTimeout(); }
            @Override
            public java.time.Duration getReadTimeout() { return config.getReadTimeout(); }
            @Override
            public java.time.Duration getWriteTimeout() { return config.getWriteTimeout(); }
            @Override
            public int getMaxConnections() { return config.getMaxConnections(); }
            @Override
            public boolean isHttp2Enabled() { return config.isHttp2Enabled(); }
            @Override
            public boolean isConnectionPoolingEnabled() { return config.isConnectionPoolingEnabled(); }
        };
    }
    
    @Override
    public void close() throws Exception {
        // HttpClient doesn't need explicit closing
    }
    
    private HttpRequest buildHttpRequest(TransportRequest request) {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
            .uri(request.getUri())
            .timeout(config.getReadTimeout());
        
        // Add headers
        request.getHeaders().forEach(builder::header);
        
        // Set method and body
        if (request.getBody() != null && request.getBody().length > 0) {
            builder.method(request.getMethod(), HttpRequest.BodyPublishers.ofByteArray(request.getBody()));
        } else {
            builder.method(request.getMethod(), HttpRequest.BodyPublishers.noBody());
        }
        
        return builder.build();
    }
    
    // Simple implementations of transport interfaces
    private static class HttpTransportResponse implements TransportResponse {
        private final int statusCode;
        private final Map<String, java.util.List<String>> headers;
        private final byte[] body;
        
        public HttpTransportResponse(int statusCode, Map<String, java.util.List<String>> headers, byte[] body) {
            this.statusCode = statusCode;
            this.headers = headers;
            this.body = body;
        }
        
        @Override
        public int getStatusCode() { return statusCode; }
        
        @Override
        public Map<String, String> getHeaders() {
            // Flatten multi-value headers to single values
            return headers.entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                    Map.Entry::getKey,
                    e -> String.join(", ", e.getValue())
                ));
        }
        
        @Override
        public byte[] getBody() { return body; }
        
        @Override
        public String getBodyAsString() { 
            return body != null ? new String(body, java.nio.charset.StandardCharsets.UTF_8) : ""; 
        }
        
        @Override
        public boolean isSuccessful() { return statusCode >= 200 && statusCode < 300; }
    }
    
    private static class SimpleTransportChunk implements TransportChunk {
        private final byte[] data;
        private final boolean isLast;
        private final boolean isError;
        private final String errorMessage;
        
        public SimpleTransportChunk(byte[] data, boolean isLast, boolean isError, String errorMessage) {
            this.data = data;
            this.isLast = isLast;
            this.isError = isError;
            this.errorMessage = errorMessage;
        }
        
        @Override
        public byte[] getData() { return data; }
        
        @Override
        public boolean isLast() { return isLast; }
        
        @Override
        public boolean isError() { return isError; }
        
        @Override
        public String getErrorMessage() { return errorMessage; }
    }
}