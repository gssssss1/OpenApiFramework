package com.ai.framework.core;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Message containing the result of a tool call
 * Properly mapped to OpenAI's tool message schema
 */
public class ToolMessage extends Message {
    
    @JsonProperty("tool_call_id")
    private String toolCallId;
    
    public ToolMessage() {
        super("tool", null);
    }
    
    public ToolMessage(String toolCallId, String content) {
        super("tool", content);
        this.toolCallId = toolCallId;
    }
    
    public static ToolMessage create(String toolCallId, String content) {
        return new ToolMessage(toolCallId, content);
    }
    
    public String getToolCallId() { return toolCallId; }
    public void setToolCallId(String toolCallId) { this.toolCallId = toolCallId; }
}