package com.ai.framework.core;

public class ImageGenerationRequest {
    private String prompt;
    private Integer n = 1;
    private String size = "1024x1024";
    private String responseFormat = "url";
    
    public ImageGenerationRequest() {}
    public ImageGenerationRequest(String prompt) { this.prompt = prompt; }
    
    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    public Integer getN() { return n; }
    public void setN(Integer n) { this.n = n; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getResponseFormat() { return responseFormat; }
    public void setResponseFormat(String responseFormat) { this.responseFormat = responseFormat; }
}