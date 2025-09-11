package com.ai.framework.core;

import java.time.Instant;
import java.util.List;

public class ImageGenerationResponse {
    private Instant created;
    private List<ImageData> data;
    
    public ImageGenerationResponse() {}
    
    public Instant getCreated() { return created; }
    public void setCreated(Instant created) { this.created = created; }
    public List<ImageData> getData() { return data; }
    public void setData(List<ImageData> data) { this.data = data; }
    
    public static class ImageData {
        private String url;
        private String b64Json;
        
        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
        public String getB64Json() { return b64Json; }
        public void setB64Json(String b64Json) { this.b64Json = b64Json; }
    }
}