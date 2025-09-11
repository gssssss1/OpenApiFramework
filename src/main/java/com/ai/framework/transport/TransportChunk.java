package com.ai.framework.transport;

/**
 * Represents a chunk of data in a streaming response
 */
public interface TransportChunk {
    
    /**
     * Get the chunk data
     */
    byte[] getData();
    
    /**
     * Check if this is the last chunk
     */
    boolean isLast();
    
    /**
     * Check if this chunk contains an error
     */
    boolean isError();
    
    /**
     * Get error details if this is an error chunk
     */
    String getErrorMessage();
}