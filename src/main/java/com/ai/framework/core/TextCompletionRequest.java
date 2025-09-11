package com.ai.framework.core;

import java.util.Map;

public class TextCompletionRequest {
    private String model;
    private String prompt;
    private Integer maxTokens;
    private Double temperature;
    private Map<String, Object> providerExtras;
    
    public TextCompletionRequest() {}
    public TextCompletionRequest(String model, String prompt) {
        this.model = model;
        this.prompt = prompt;
    }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    public Integer getMaxTokens() { return maxTokens; }
    public void setMaxTokens(Integer maxTokens) { this.maxTokens = maxTokens; }
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    public Map<String, Object> getProviderExtras() { return providerExtras; }
    public void setProviderExtras(Map<String, Object> providerExtras) { this.providerExtras = providerExtras; }
}