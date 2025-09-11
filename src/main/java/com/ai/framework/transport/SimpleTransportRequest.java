package com.ai.framework.transport;

import java.net.URI;
import java.util.Map;
import java.util.HashMap;

/**
 * Simple implementation of TransportRequest
 */
public class SimpleTransportRequest implements TransportRequest {
    
    private final String method;
    private final URI uri;
    private final Map<String, String> headers;
    private final byte[] body;
    private final Map<String, Object> metadata;
    
    public SimpleTransportRequest(String method, URI uri, Map<String, String> headers, byte[] body) {
        this.method = method;
        this.uri = uri;
        this.headers = new HashMap<>(headers != null ? headers : Map.of());
        this.body = body;
        this.metadata = new HashMap<>();
    }
    
    @Override
    public String getMethod() { return method; }
    
    @Override
    public URI getUri() { return uri; }
    
    @Override
    public Map<String, String> getHeaders() { return headers; }
    
    @Override
    public byte[] getBody() { return body; }
    
    @Override
    public Map<String, Object> getMetadata() { return metadata; }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private String method;
        private URI uri;
        private Map<String, String> headers = new HashMap<>();
        private byte[] body;
        
        public Builder method(String method) {
            this.method = method;
            return this;
        }
        
        public Builder uri(URI uri) {
            this.uri = uri;
            return this;
        }
        
        public Builder header(String name, String value) {
            this.headers.put(name, value);
            return this;
        }
        
        public Builder headers(Map<String, String> headers) {
            this.headers.putAll(headers);
            return this;
        }
        
        public Builder body(byte[] body) {
            this.body = body;
            return this;
        }
        
        public Builder body(String body) {
            this.body = body != null ? body.getBytes(java.nio.charset.StandardCharsets.UTF_8) : null;
            return this;
        }
        
        public SimpleTransportRequest build() {
            return new SimpleTransportRequest(method, uri, headers, body);
        }
    }
}