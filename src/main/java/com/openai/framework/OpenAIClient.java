package com.openai.framework;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/**
 * Main OpenAI API client for making requests to OpenAI services
 */
public class OpenAIClient {
    private static final String DEFAULT_BASE_URL = "https://api.openai.com/v1";
    
    private final String apiKey;
    private final String baseUrl;
    private final ObjectMapper objectMapper;
    
    public OpenAIClient(String apiKey) {
        this(apiKey, DEFAULT_BASE_URL);
    }
    
    public OpenAIClient(String apiKey, String baseUrl) {
        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalArgumentException("API key cannot be null or empty");
        }
        
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }
    
    /**
     * Create a chat completion request
     */
    public ChatCompletionResponse createChatCompletion(ChatCompletionRequest request) throws OpenAIException {
        try {
            String requestBody = objectMapper.writeValueAsString(request);
            
            URL url = new URL(baseUrl + "/chat/completions");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Authorization", "Bearer " + apiKey);
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Accept", "application/json");
            connection.setDoOutput(true);
            connection.setConnectTimeout(30000);
            connection.setReadTimeout(60000);
            
            // Send request
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = requestBody.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
            
            // Read response
            int responseCode = connection.getResponseCode();
            InputStream inputStream = responseCode >= 200 && responseCode < 300 
                ? connection.getInputStream() 
                : connection.getErrorStream();
            
            StringBuilder response = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                String responseLine;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }
            }
            
            if (responseCode < 200 || responseCode >= 300) {
                throw new OpenAIException("API request failed with status: " + responseCode 
                    + ", body: " + response.toString());
            }
            
            return objectMapper.readValue(response.toString(), ChatCompletionResponse.class);
            
        } catch (Exception e) {
            throw new OpenAIException("Failed to create chat completion", e);
        }
    }
    
    /**
     * Create a text completion request
     */
    public CompletionResponse createCompletion(CompletionRequest request) throws OpenAIException {
        try {
            String requestBody = objectMapper.writeValueAsString(request);
            
            URL url = new URL(baseUrl + "/completions");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Authorization", "Bearer " + apiKey);
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Accept", "application/json");
            connection.setDoOutput(true);
            connection.setConnectTimeout(30000);
            connection.setReadTimeout(60000);
            
            // Send request
            try (OutputStream os = connection.getOutputStream()) {
                byte[] input = requestBody.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
            
            // Read response
            int responseCode = connection.getResponseCode();
            InputStream inputStream = responseCode >= 200 && responseCode < 300 
                ? connection.getInputStream() 
                : connection.getErrorStream();
            
            StringBuilder response = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                String responseLine;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }
            }
            
            if (responseCode < 200 || responseCode >= 300) {
                throw new OpenAIException("API request failed with status: " + responseCode 
                    + ", body: " + response.toString());
            }
            
            return objectMapper.readValue(response.toString(), CompletionResponse.class);
            
        } catch (Exception e) {
            throw new OpenAIException("Failed to create completion", e);
        }
    }
    
    /**
     * Get client information for testing
     */
    public String getClientInfo() {
        return "OpenAI Java Framework Client - Base URL: " + baseUrl;
    }
}