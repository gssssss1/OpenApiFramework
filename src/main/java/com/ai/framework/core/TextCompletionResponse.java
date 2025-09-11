package com.ai.framework.core;

import java.time.Instant;
import java.util.List;

public class TextCompletionResponse {
    private String id;
    private String model;
    private Instant created;
    private List<TextChoice> choices;
    private Usage usage;
    
    public TextCompletionResponse() {}
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Instant getCreated() { return created; }
    public void setCreated(Instant created) { this.created = created; }
    public List<TextChoice> getChoices() { return choices; }
    public void setChoices(List<TextChoice> choices) { this.choices = choices; }
    public Usage getUsage() { return usage; }
    public void setUsage(Usage usage) { this.usage = usage; }
    
    public static class TextChoice {
        private String text;
        private Integer index;
        private String finishReason;
        
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public Integer getIndex() { return index; }
        public void setIndex(Integer index) { this.index = index; }
        public String getFinishReason() { return finishReason; }
        public void setFinishReason(String finishReason) { this.finishReason = finishReason; }
    }
}