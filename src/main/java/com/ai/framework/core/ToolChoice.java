package com.ai.framework.core;

import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Map;

/**
 * Controls which tools the model can call
 */
public class ToolChoice {
    
    private final Object value;
    
    private ToolChoice(Object value) {
        this.value = value;
    }
    
    // Factory methods for common tool choice options
    public static ToolChoice auto() {
        return new ToolChoice("auto");
    }
    
    public static ToolChoice none() {
        return new ToolChoice("none");
    }
    
    public static ToolChoice required() {
        return new ToolChoice("required");
    }
    
    public static ToolChoice function(String functionName) {
        return new ToolChoice(Map.of(
            "type", "function",
            "function", Map.of("name", functionName)
        ));
    }
    
    @JsonValue
    public Object getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return value.toString();
    }
}