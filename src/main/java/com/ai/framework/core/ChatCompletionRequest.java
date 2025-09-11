package com.ai.framework.core;

import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Universal chat completion request that works across different AI providers
 */
public class ChatCompletionRequest {
    
    private String model;
    private List<Message> messages;
    private Integer maxTokens;
    private Double temperature;
    private Double topP;
    private Integer n;
    private List<String> stop;
    private Boolean stream;
    private String user;
    
    // Tool calling support (OpenAI 2024 schema)
    private List<Tool> tools;
    
    @JsonProperty("tool_choice")
    private ToolChoice toolChoice;
    
    @JsonProperty("parallel_tool_calls")
    private Boolean parallelToolCalls;
    
    // Provider-specific extensions
    private Map<String, Object> providerExtras;
    
    public ChatCompletionRequest() {}
    
    public ChatCompletionRequest(String model, List<Message> messages) {
        this.model = model;
        this.messages = messages;
    }
    
    // Getters and setters
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public List<Message> getMessages() { return messages; }
    public void setMessages(List<Message> messages) { this.messages = messages; }
    
    public Integer getMaxTokens() { return maxTokens; }
    public void setMaxTokens(Integer maxTokens) { this.maxTokens = maxTokens; }
    
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    
    public Double getTopP() { return topP; }
    public void setTopP(Double topP) { this.topP = topP; }
    
    public Integer getN() { return n; }
    public void setN(Integer n) { this.n = n; }
    
    public List<String> getStop() { return stop; }
    public void setStop(List<String> stop) { this.stop = stop; }
    
    public Boolean getStream() { return stream; }
    public void setStream(Boolean stream) { this.stream = stream; }
    
    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }
    
    public List<Tool> getTools() { return tools; }
    public void setTools(List<Tool> tools) { this.tools = tools; }
    
    public ToolChoice getToolChoice() { return toolChoice; }
    public void setToolChoice(ToolChoice toolChoice) { this.toolChoice = toolChoice; }
    
    public Boolean getParallelToolCalls() { return parallelToolCalls; }
    public void setParallelToolCalls(Boolean parallelToolCalls) { this.parallelToolCalls = parallelToolCalls; }
    
    public Map<String, Object> getProviderExtras() { return providerExtras; }
    public void setProviderExtras(Map<String, Object> providerExtras) { this.providerExtras = providerExtras; }
}