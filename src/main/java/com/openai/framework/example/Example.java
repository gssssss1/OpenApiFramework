package com.openai.framework.example;

import com.openai.framework.OpenAIClient;

/**
 * Example usage of the OpenAI Java Framework
 */
public class Example {
    
    public static void main(String[] args) {
        System.out.println("OpenAI Java Framework Example");
        System.out.println("============================");
        
        // Note: You would normally provide your actual OpenAI API key
        // For demo purposes, we'll create a client with a placeholder
        try {
            // Create client with placeholder key for demo
            OpenAIClient client = new OpenAIClient("demo-api-key");
            
            // Show client info
            System.out.println("Client Info: " + client.getClientInfo());
            System.out.println("Framework initialized successfully!");
            
            // Note: Actual API calls would require a real API key
            System.out.println("\nTo use this framework:");
            System.out.println("1. Set your OpenAI API key");
            System.out.println("2. Create a ChatCompletionRequest with your messages");
            System.out.println("3. Call client.createChatCompletion(request)");
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}