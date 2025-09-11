package com.ai.framework.transport;

import java.time.Duration;

/**
 * Configuration for transport layer
 */
public interface TransportConfig {
    
    /**
     * Get connection timeout
     */
    Duration getConnectTimeout();
    
    /**
     * Get read timeout
     */
    Duration getReadTimeout();
    
    /**
     * Get write timeout
     */
    Duration getWriteTimeout();
    
    /**
     * Get maximum number of connections
     */
    int getMaxConnections();
    
    /**
     * Check if HTTP/2 is enabled
     */
    boolean isHttp2Enabled();
    
    /**
     * Check if connection pooling is enabled
     */
    boolean isConnectionPoolingEnabled();
}