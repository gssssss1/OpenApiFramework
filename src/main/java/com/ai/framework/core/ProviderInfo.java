package com.ai.framework.core;

import java.util.List;

/**
 * Information about an AI provider
 */
public class ProviderInfo {
    
    private String name;
    private String version;
    private String baseUrl;
    private List<String> supportedCapabilities;
    private boolean supportsStreaming;
    
    public ProviderInfo() {}
    
    public ProviderInfo(String name, String version, String baseUrl) {
        this.name = name;
        this.version = version;
        this.baseUrl = baseUrl;
    }
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
    
    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }
    
    public List<String> getSupportedCapabilities() { return supportedCapabilities; }
    public void setSupportedCapabilities(List<String> supportedCapabilities) { 
        this.supportedCapabilities = supportedCapabilities; 
    }
    
    public boolean isSupportsStreaming() { return supportsStreaming; }
    public void setSupportsStreaming(boolean supportsStreaming) { this.supportsStreaming = supportsStreaming; }
}