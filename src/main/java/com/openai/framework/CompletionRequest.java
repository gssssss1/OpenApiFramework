package com.openai.framework;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request model for OpenAI Text Completion API
 */
public class CompletionRequest {
    
    @JsonProperty("model")
    private String model;
    
    @JsonProperty("prompt")
    private String prompt;
    
    @JsonProperty("max_tokens")
    private Integer maxTokens;
    
    @JsonProperty("temperature")
    private Double temperature;
    
    @JsonProperty("top_p")
    private Double topP;
    
    @JsonProperty("n")
    private Integer n;
    
    @JsonProperty("stop")
    private String stop;
    
    // Constructors
    public CompletionRequest() {}
    
    public CompletionRequest(String model, String prompt) {
        this.model = model;
        this.prompt = prompt;
    }
    
    // Getters and Setters
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    
    public Integer getMaxTokens() { return maxTokens; }
    public void setMaxTokens(Integer maxTokens) { this.maxTokens = maxTokens; }
    
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    
    public Double getTopP() { return topP; }
    public void setTopP(Double topP) { this.topP = topP; }
    
    public Integer getN() { return n; }
    public void setN(Integer n) { this.n = n; }
    
    public String getStop() { return stop; }
    public void setStop(String stop) { this.stop = stop; }
}