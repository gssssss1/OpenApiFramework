package com.openai.framework;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Response model for OpenAI Text Completion API
 */
public class CompletionResponse {
    
    @JsonProperty("id")
    private String id;
    
    @JsonProperty("object")
    private String object;
    
    @JsonProperty("created")
    private Long created;
    
    @JsonProperty("model")
    private String model;
    
    @JsonProperty("choices")
    private List<Choice> choices;
    
    @JsonProperty("usage")
    private ChatCompletionResponse.Usage usage;
    
    // Constructors
    public CompletionResponse() {}
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getObject() { return object; }
    public void setObject(String object) { this.object = object; }
    
    public Long getCreated() { return created; }
    public void setCreated(Long created) { this.created = created; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public List<Choice> getChoices() { return choices; }
    public void setChoices(List<Choice> choices) { this.choices = choices; }
    
    public ChatCompletionResponse.Usage getUsage() { return usage; }
    public void setUsage(ChatCompletionResponse.Usage usage) { this.usage = usage; }
    
    // Inner class for completion choices
    public static class Choice {
        @JsonProperty("text")
        private String text;
        
        @JsonProperty("index")
        private Integer index;
        
        @JsonProperty("logprobs")
        private Object logprobs;
        
        @JsonProperty("finish_reason")
        private String finishReason;
        
        // Constructors
        public Choice() {}
        
        // Getters and Setters
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        
        public Integer getIndex() { return index; }
        public void setIndex(Integer index) { this.index = index; }
        
        public Object getLogprobs() { return logprobs; }
        public void setLogprobs(Object logprobs) { this.logprobs = logprobs; }
        
        public String getFinishReason() { return finishReason; }
        public void setFinishReason(String finishReason) { this.finishReason = finishReason; }
    }
}