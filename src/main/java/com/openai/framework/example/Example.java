package com.openai.framework.example;

import com.openai.framework.*;
import java.util.Arrays;

/**
 * Example usage of the OpenAI Java Framework
 */
public class Example {
    
    public static void main(String[] args) {
        System.out.println("OpenAI Java Framework Example");
        System.out.println("============================");
        
        // Check if API key is provided
        String apiKey = System.getenv("OPENAI_API_KEY");
        if (apiKey == null || apiKey.trim().isEmpty()) {
            apiKey = "demo-api-key-placeholder";
        }
        
        try {
            // Create client
            OpenAIClient client = new OpenAIClient(apiKey);
            
            // Show client info
            System.out.println("Client Info: " + client.getClientInfo());
            System.out.println("Framework initialized successfully!");
            
            // Demonstrate chat completion request structure
            System.out.println("\n=== Chat Completion Example ===");
            ChatCompletionRequest chatRequest = new ChatCompletionRequest("gpt-3.5-turbo", 
                Arrays.asList(
                    ChatMessage.system("You are a helpful assistant."),
                    ChatMessage.user("Hello! How are you?")
                ));
            chatRequest.setMaxTokens(100);
            chatRequest.setTemperature(0.7);
            
            System.out.println("Chat request created with model: " + chatRequest.getModel());
            System.out.println("Number of messages: " + chatRequest.getMessages().size());
            
            // Demonstrate text completion request structure
            System.out.println("\n=== Text Completion Example ===");
            CompletionRequest completionRequest = new CompletionRequest("text-davinci-003", 
                "The future of artificial intelligence is");
            completionRequest.setMaxTokens(50);
            completionRequest.setTemperature(0.8);
            
            System.out.println("Completion request created with model: " + completionRequest.getModel());
            System.out.println("Prompt: " + completionRequest.getPrompt());
            
            // Instructions for real usage
            System.out.println("\n=== Framework Usage Instructions ===");
            if (apiKey.equals("demo-api-key-placeholder")) {
                System.out.println("To make real API calls:");
                System.out.println("1. Set OPENAI_API_KEY environment variable");
                System.out.println("2. Use client.createChatCompletion(chatRequest)");
                System.out.println("3. Use client.createCompletion(completionRequest)");
                System.out.println("4. Handle OpenAIException for error cases");
            } else {
                System.out.println("API key detected! Framework ready for real API calls.");
                System.out.println("Note: Actual API calls not demonstrated to avoid charges.");
            }
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}