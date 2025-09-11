package com.ai.framework.core;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a tool (function) that can be called by the AI model
 */
public class Tool {
    
    @JsonProperty("type")
    private String type = "function";
    
    @JsonProperty("function")
    private FunctionDefinition function;
    
    public Tool() {}
    
    public Tool(FunctionDefinition function) {
        this.function = function;
    }
    
    public static Tool function(FunctionDefinition function) {
        return new Tool(function);
    }
    
    // Getters and setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public FunctionDefinition getFunction() { return function; }
    public void setFunction(FunctionDefinition function) { this.function = function; }
}