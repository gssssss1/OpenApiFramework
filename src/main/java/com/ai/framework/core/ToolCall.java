package com.ai.framework.core;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a tool call made by the AI model
 */
public class ToolCall {
    
    @JsonProperty("id")
    private String id;
    
    @JsonProperty("type")
    private String type = "function";
    
    @JsonProperty("function")
    private FunctionCall function;
    
    public ToolCall() {}
    
    public ToolCall(String id, FunctionCall function) {
        this.id = id;
        this.function = function;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public FunctionCall getFunction() { return function; }
    public void setFunction(FunctionCall function) { this.function = function; }
    
    /**
     * Represents the function call details
     */
    public static class FunctionCall {
        @JsonProperty("name")
        private String name;
        
        @JsonProperty("arguments")
        private String arguments; // JSON string of function arguments
        
        public FunctionCall() {}
        
        public FunctionCall(String name, String arguments) {
            this.name = name;
            this.arguments = arguments;
        }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getArguments() { return arguments; }
        public void setArguments(String arguments) { this.arguments = arguments; }
    }
}