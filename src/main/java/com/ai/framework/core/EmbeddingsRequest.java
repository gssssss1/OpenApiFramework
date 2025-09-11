package com.ai.framework.core;

import java.util.List;

public class EmbeddingsRequest {
    private String model;
    private List<String> input;
    private String user;
    
    public EmbeddingsRequest() {}
    public EmbeddingsRequest(String model, List<String> input) {
        this.model = model;
        this.input = input;
    }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public List<String> getInput() { return input; }
    public void setInput(List<String> input) { this.input = input; }
    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }
}