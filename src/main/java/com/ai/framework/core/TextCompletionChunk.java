package com.ai.framework.core;

public class TextCompletionChunk {
    private String id;
    private String text;
    private boolean isLast;
    
    public TextCompletionChunk() {}
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public boolean isLast() { return isLast; }
    public void setLast(boolean last) { isLast = last; }
}