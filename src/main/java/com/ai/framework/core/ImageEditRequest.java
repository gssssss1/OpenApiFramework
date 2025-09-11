package com.ai.framework.core;

public class ImageEditRequest {
    private String image; // base64 or file path
    private String mask;
    private String prompt;
    private Integer n = 1;
    private String size = "1024x1024";
    
    public ImageEditRequest() {}
    
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getMask() { return mask; }
    public void setMask(String mask) { this.mask = mask; }
    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
    public Integer getN() { return n; }
    public void setN(Integer n) { this.n = n; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
}