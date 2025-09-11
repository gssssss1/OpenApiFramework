package com.ai.framework.config;

import java.time.Duration;

/**
 * Configuration for transport layer
 */
public class TransportConfig {
    
    private Duration connectTimeout = Duration.ofSeconds(30);
    private Duration readTimeout = Duration.ofMinutes(2);
    private Duration writeTimeout = Duration.ofSeconds(30);
    private int maxConnections = 50;
    private boolean http2Enabled = true;
    private boolean connectionPoolingEnabled = true;
    
    public TransportConfig() {}
    
    // Getters and setters
    public Duration getConnectTimeout() { return connectTimeout; }
    public void setConnectTimeout(Duration connectTimeout) { this.connectTimeout = connectTimeout; }
    
    public Duration getReadTimeout() { return readTimeout; }
    public void setReadTimeout(Duration readTimeout) { this.readTimeout = readTimeout; }
    
    public Duration getWriteTimeout() { return writeTimeout; }
    public void setWriteTimeout(Duration writeTimeout) { this.writeTimeout = writeTimeout; }
    
    public int getMaxConnections() { return maxConnections; }
    public void setMaxConnections(int maxConnections) { this.maxConnections = maxConnections; }
    
    public boolean isHttp2Enabled() { return http2Enabled; }
    public void setHttp2Enabled(boolean http2Enabled) { this.http2Enabled = http2Enabled; }
    
    public boolean isConnectionPoolingEnabled() { return connectionPoolingEnabled; }
    public void setConnectionPoolingEnabled(boolean connectionPoolingEnabled) { 
        this.connectionPoolingEnabled = connectionPoolingEnabled; 
    }
}