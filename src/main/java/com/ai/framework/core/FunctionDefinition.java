package com.ai.framework.core;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * Defines a function that can be called by the AI model
 */
public class FunctionDefinition {
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("description")
    private String description;
    
    @JsonProperty("parameters")
    private Map<String, Object> parameters;
    
    @JsonProperty("strict")
    private Boolean strict;
    
    public FunctionDefinition() {}
    
    public FunctionDefinition(String name, String description, Map<String, Object> parameters) {
        this.name = name;
        this.description = description;
        this.parameters = parameters;
    }
    
    // Builder pattern for easier construction
    public static Builder builder() {
        return new Builder();
    }
    
    public static class Builder {
        private String name;
        private String description;
        private Map<String, Object> parameters;
        private Boolean strict;
        
        public Builder name(String name) {
            this.name = name;
            return this;
        }
        
        public Builder description(String description) {
            this.description = description;
            return this;
        }
        
        public Builder parameters(Map<String, Object> parameters) {
            this.parameters = parameters;
            return this;
        }
        
        public Builder strict(Boolean strict) {
            this.strict = strict;
            return this;
        }
        
        public FunctionDefinition build() {
            FunctionDefinition def = new FunctionDefinition(name, description, parameters);
            def.setStrict(strict);
            return def;
        }
    }
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Map<String, Object> getParameters() { return parameters; }
    public void setParameters(Map<String, Object> parameters) { this.parameters = parameters; }
    public Boolean getStrict() { return strict; }
    public void setStrict(Boolean strict) { this.strict = strict; }
}