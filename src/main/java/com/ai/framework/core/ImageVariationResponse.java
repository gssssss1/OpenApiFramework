package com.ai.framework.core;

import java.time.Instant;
import java.util.List;

public class ImageVariationResponse {
    private Instant created;
    private List<ImageGenerationResponse.ImageData> data;
    
    public ImageVariationResponse() {}
    
    public Instant getCreated() { return created; }
    public void setCreated(Instant created) { this.created = created; }
    public List<ImageGenerationResponse.ImageData> getData() { return data; }
    public void setData(List<ImageGenerationResponse.ImageData> data) { this.data = data; }
}