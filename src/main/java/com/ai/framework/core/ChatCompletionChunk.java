package com.ai.framework.core;

import java.time.Instant;
import java.util.List;

/**
 * Chunk of data from a streaming chat completion
 */
public class ChatCompletionChunk {
    
    private String id;
    private String object;
    private Instant created;
    private String model;
    private List<ChoiceDelta> choices;
    
    public ChatCompletionChunk() {}
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getObject() { return object; }
    public void setObject(String object) { this.object = object; }
    
    public Instant getCreated() { return created; }
    public void setCreated(Instant created) { this.created = created; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public List<ChoiceDelta> getChoices() { return choices; }
    public void setChoices(List<ChoiceDelta> choices) { this.choices = choices; }
    
    public MessageDelta getDelta() {
        if (choices != null && !choices.isEmpty()) {
            return choices.get(0).getDelta();
        }
        return null;
    }
    
    // Inner class for streaming deltas
    public static class ChoiceDelta {
        private Integer index;
        private MessageDelta delta;
        private String finishReason;
        
        public ChoiceDelta() {}
        
        public Integer getIndex() { return index; }
        public void setIndex(Integer index) { this.index = index; }
        
        public MessageDelta getDelta() { return delta; }
        public void setDelta(MessageDelta delta) { this.delta = delta; }
        
        public String getFinishReason() { return finishReason; }
        public void setFinishReason(String finishReason) { this.finishReason = finishReason; }
    }
    
    // Delta for incremental message updates
    public static class MessageDelta {
        private String role;
        private String content;
        
        public MessageDelta() {}
        
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        
        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }
    }
}