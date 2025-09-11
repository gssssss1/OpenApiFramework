package com.openai.framework;

/**
 * Custom exception for OpenAI API related errors
 */
public class OpenAIException extends Exception {
    
    public OpenAIException(String message) {
        super(message);
    }
    
    public OpenAIException(String message, Throwable cause) {
        super(message, cause);
    }
}