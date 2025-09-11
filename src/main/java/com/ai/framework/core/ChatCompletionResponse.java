package com.ai.framework.core;

import java.time.Instant;
import java.util.List;
import java.util.Map;

/**
 * Universal chat completion response
 */
public class ChatCompletionResponse {
    
    private String id;
    private String object;
    private Instant created;
    private String model;
    private List<Choice> choices;
    private Usage usage;
    private Map<String, Object> providerExtras;
    
    public ChatCompletionResponse() {}
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getObject() { return object; }
    public void setObject(String object) { this.object = object; }
    
    public Instant getCreated() { return created; }
    public void setCreated(Instant created) { this.created = created; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public List<Choice> getChoices() { return choices; }
    public void setChoices(List<Choice> choices) { this.choices = choices; }
    
    public Usage getUsage() { return usage; }
    public void setUsage(Usage usage) { this.usage = usage; }
    
    public Map<String, Object> getProviderExtras() { return providerExtras; }
    public void setProviderExtras(Map<String, Object> providerExtras) { this.providerExtras = providerExtras; }
    
    // Inner classes
    public static class Choice {
        private Integer index;
        private Message message;
        private String finishReason;
        private Map<String, Object> metadata;
        
        public Choice() {}
        
        public Integer getIndex() { return index; }
        public void setIndex(Integer index) { this.index = index; }
        
        public Message getMessage() { return message; }
        public void setMessage(Message message) { this.message = message; }
        
        public String getFinishReason() { return finishReason; }
        public void setFinishReason(String finishReason) { this.finishReason = finishReason; }
        
        public Map<String, Object> getMetadata() { return metadata; }
        public void setMetadata(Map<String, Object> metadata) { this.metadata = metadata; }
    }
}