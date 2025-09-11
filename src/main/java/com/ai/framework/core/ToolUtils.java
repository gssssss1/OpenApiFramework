package com.ai.framework.core;

import java.util.Map;
import java.util.List;
import java.util.HashMap;

/**
 * Utility class for creating function definitions with common parameter schemas
 */
public class ToolUtils {
    
    /**
     * Create a simple string parameter
     */
    public static Map<String, Object> stringParam(String description) {
        return Map.of(
            "type", "string",
            "description", description
        );
    }
    
    /**
     * Create an integer parameter
     */
    public static Map<String, Object> intParam(String description) {
        return Map.of(
            "type", "integer",
            "description", description
        );
    }
    
    /**
     * Create a number parameter
     */
    public static Map<String, Object> numberParam(String description) {
        return Map.of(
            "type", "number",
            "description", description
        );
    }
    
    /**
     * Create a boolean parameter
     */
    public static Map<String, Object> booleanParam(String description) {
        return Map.of(
            "type", "boolean",
            "description", description
        );
    }
    
    /**
     * Create an enum parameter
     */
    public static Map<String, Object> enumParam(String description, List<String> values) {
        return Map.of(
            "type", "string",
            "description", description,
            "enum", values
        );
    }
    
    /**
     * Create an object parameter schema
     */
    public static Map<String, Object> objectSchema(Map<String, Map<String, Object>> properties, List<String> required) {
        Map<String, Object> schema = new HashMap<>();
        schema.put("type", "object");
        schema.put("properties", properties);
        if (required != null && !required.isEmpty()) {
            schema.put("required", required);
        }
        return schema;
    }
    
    /**
     * Create a complete function definition for a weather function
     */
    public static FunctionDefinition weatherFunction() {
        Map<String, Object> parameters = objectSchema(
            Map.of(
                "location", stringParam("The city and state, e.g. San Francisco, CA"),
                "unit", enumParam("The temperature unit", List.of("celsius", "fahrenheit"))
            ),
            List.of("location")
        );
        
        return FunctionDefinition.builder()
            .name("get_current_weather")
            .description("Get the current weather in a given location")
            .parameters(parameters)
            .build();
    }
    
    /**
     * Create a function definition for sending emails
     */
    public static FunctionDefinition emailFunction() {
        Map<String, Object> parameters = objectSchema(
            Map.of(
                "to", stringParam("Email recipient address"),
                "subject", stringParam("Email subject line"),
                "body", stringParam("Email body content")
            ),
            List.of("to", "subject", "body")
        );
        
        return FunctionDefinition.builder()
            .name("send_email")
            .description("Send an email to a recipient")
            .parameters(parameters)
            .build();
    }
    
    /**
     * Create a function definition for calculating math expressions
     */
    public static FunctionDefinition calculatorFunction() {
        Map<String, Object> parameters = objectSchema(
            Map.of(
                "expression", stringParam("Mathematical expression to evaluate, e.g. '2+2*3'")
            ),
            List.of("expression")
        );
        
        return FunctionDefinition.builder()
            .name("calculate")
            .description("Evaluate a mathematical expression")
            .parameters(parameters)
            .build();
    }
}