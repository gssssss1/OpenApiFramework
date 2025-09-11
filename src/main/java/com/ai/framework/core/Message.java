package com.ai.framework.core;

import java.util.Map;

/**
 * Universal message format for chat interactions
 */
public class Message {
    
    private String role;
    private String content;
    private String name;
    private Map<String, Object> metadata;
    
    public Message() {}
    
    public Message(String role, String content) {
        this.role = role;
        this.content = content;
    }
    
    public Message(String role, String content, String name) {
        this.role = role;
        this.content = content;
        this.name = name;
    }
    
    // Static factory methods for common message types
    public static Message user(String content) {
        return new Message("user", content);
    }
    
    public static Message assistant(String content) {
        return new Message("assistant", content);
    }
    
    public static Message system(String content) {
        return new Message("system", content);
    }
    
    public static Message function(String content, String functionName) {
        return new Message("function", content, functionName);
    }
    
    // Getters and setters
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Map<String, Object> getMetadata() { return metadata; }
    public void setMetadata(Map<String, Object> metadata) { this.metadata = metadata; }
}