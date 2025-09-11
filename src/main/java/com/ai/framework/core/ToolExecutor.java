package com.ai.framework.core;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

/**
 * Executes tool calls by delegating to registered functions
 */
public interface ToolExecutor {
    
    /**
     * Execute a tool call and return the result
     */
    CompletableFuture<String> execute(ToolCall toolCall);
    
    /**
     * Register a function that can be called by tools
     */
    void registerFunction(String name, Function<Map<String, Object>, Object> function);
    
    /**
     * Check if a function is registered
     */
    boolean hasFunction(String name);
    
    /**
     * Default implementation that manages function registry
     */
    class DefaultToolExecutor implements ToolExecutor {
        
        private final Map<String, Function<Map<String, Object>, Object>> functions = new java.util.concurrent.ConcurrentHashMap<>();
        private final ObjectMapper objectMapper = new ObjectMapper();
        
        @Override
        public CompletableFuture<String> execute(ToolCall toolCall) {
            return CompletableFuture.supplyAsync(() -> {
                try {
                    String functionName = toolCall.getFunction().getName();
                    String argumentsJson = toolCall.getFunction().getArguments();
                    
                    Function<Map<String, Object>, Object> function = functions.get(functionName);
                    if (function == null) {
                        throw new IllegalArgumentException("Function not found: " + functionName);
                    }
                    
                    // Parse arguments from JSON
                    @SuppressWarnings("unchecked")
                    Map<String, Object> arguments = objectMapper.readValue(argumentsJson, Map.class);
                    
                    // Execute function and return result as JSON string
                    Object result = function.apply(arguments);
                    return objectMapper.writeValueAsString(result);
                    
                } catch (Exception e) {
                    throw new RuntimeException("Tool execution failed: " + e.getMessage(), e);
                }
            });
        }
        
        @Override
        public void registerFunction(String name, Function<Map<String, Object>, Object> function) {
            functions.put(name, function);
        }
        
        @Override
        public boolean hasFunction(String name) {
            return functions.containsKey(name);
        }
    }
}