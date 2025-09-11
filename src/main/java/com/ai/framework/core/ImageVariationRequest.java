package com.ai.framework.core;

public class ImageVariationRequest {
    private String image; // base64 or file path
    private Integer n = 1;
    private String size = "1024x1024";
    
    public ImageVariationRequest() {}
    
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public Integer getN() { return n; }
    public void setN(Integer n) { this.n = n; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
}