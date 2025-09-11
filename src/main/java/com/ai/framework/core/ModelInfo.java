package com.ai.framework.core;

import java.util.List;

/**
 * Information about a specific AI model
 */
public class ModelInfo {
    
    private String id;
    private String name;
    private String description;
    private String provider;
    private List<String> capabilities;
    private Integer maxTokens;
    private boolean supportsStreaming;
    
    public ModelInfo() {}
    
    public ModelInfo(String id, String name, String provider) {
        this.id = id;
        this.name = name;
        this.provider = provider;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }
    
    public List<String> getCapabilities() { return capabilities; }
    public void setCapabilities(List<String> capabilities) { this.capabilities = capabilities; }
    
    public Integer getMaxTokens() { return maxTokens; }
    public void setMaxTokens(Integer maxTokens) { this.maxTokens = maxTokens; }
    
    public boolean isSupportsStreaming() { return supportsStreaming; }
    public void setSupportsStreaming(boolean supportsStreaming) { this.supportsStreaming = supportsStreaming; }
}