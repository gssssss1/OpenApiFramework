package com.ai.framework.core;

import java.util.List;

public class ModerationRequest {
    private List<String> input;
    private String model = "text-moderation-latest";
    
    public ModerationRequest() {}
    public ModerationRequest(List<String> input) { this.input = input; }
    
    public List<String> getInput() { return input; }
    public void setInput(List<String> input) { this.input = input; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
}