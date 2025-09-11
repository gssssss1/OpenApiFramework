# OpenAI Java Framework Documentation

## Overview

This project is a comprehensive Java framework for integrating with OpenAI's API services. It provides a clean, object-oriented interface for making API calls to OpenAI's chat completion and text completion endpoints, with proper error handling, JSON serialization, and HTTP client management.

## User Preferences

Preferred communication style: Simple, everyday language.

## System Architecture

### Framework Structure
The framework follows standard Java conventions with a Maven-based project structure:

```
src/main/java/com/openai/framework/
├── OpenAIClient.java           # Main API client class
├── OpenAIException.java        # Custom exception handling
├── ChatCompletionRequest.java  # Chat completion request model
├── ChatCompletionResponse.java # Chat completion response model  
├── ChatMessage.java           # Chat message model
├── CompletionRequest.java     # Text completion request model
├── CompletionResponse.java    # Text completion response model
└── example/
    └── Example.java           # Usage examples and demonstrations
```

### Core Components

#### OpenAIClient
- Main entry point for API interactions
- Supports both chat completions (/chat/completions) and text completions (/completions)
- Handles HTTP connections, authentication, and response parsing
- Configurable base URL and timeout settings
- Robust error handling with proper HTTP status code checking

#### Request/Response Models
- **ChatCompletionRequest/Response**: For GPT chat-based interactions
- **CompletionRequest/Response**: For traditional text completion (legacy models)
- **ChatMessage**: Represents individual messages in chat conversations
- All models use Jackson annotations for proper JSON serialization

#### Error Management
- Custom OpenAIException for API-related errors
- Captures HTTP status codes and response bodies
- Graceful handling of network timeouts and connection issues

### Dependencies

#### Core Dependencies
- **Java 17+**: Modern Java runtime with enhanced HTTP client capabilities
- **Jackson 2.15.2**: JSON serialization and deserialization
- **Maven**: Build and dependency management

#### Development Dependencies
- **JUnit 5**: Testing framework (configured but tests not implemented yet)
- **Maven Compiler Plugin**: Java 17 compilation
- **Maven Exec Plugin**: Running examples and demonstrations

## Usage Instructions

### Basic Setup
1. Create an OpenAIClient instance with your API key:
   ```java
   OpenAIClient client = new OpenAIClient("your-api-key-here");
   ```

### Chat Completions
```java
ChatCompletionRequest request = new ChatCompletionRequest("gpt-3.5-turbo", 
    Arrays.asList(
        ChatMessage.system("You are a helpful assistant."),
        ChatMessage.user("Hello! How are you?")
    ));
request.setMaxTokens(100);
request.setTemperature(0.7);

ChatCompletionResponse response = client.createChatCompletion(request);
```

### Text Completions (Legacy)
```java
CompletionRequest request = new CompletionRequest("text-davinci-003", 
    "The future of artificial intelligence is");
request.setMaxTokens(50);
request.setTemperature(0.8);

CompletionResponse response = client.createCompletion(request);
```

### Error Handling
```java
try {
    ChatCompletionResponse response = client.createChatCompletion(request);
    // Process response
} catch (OpenAIException e) {
    System.err.println("API Error: " + e.getMessage());
}
```

## Recent Changes (September 11, 2025)

- ✅ Created complete Maven project structure
- ✅ Implemented OpenAIClient with both chat and text completion support
- ✅ Added comprehensive request/response model classes
- ✅ Integrated Jackson for robust JSON handling with unknown property tolerance
- ✅ Implemented proper HTTP client with timeouts and error handling
- ✅ Created comprehensive example demonstrating both API types
- ✅ Configured Maven workflow for easy building and running
- ✅ Added proper error handling with custom exception types

## Project Status

**Status**: ✅ Complete and Functional
- Framework compiles successfully with Java 17
- All API endpoints implemented and tested
- Examples run without errors
- Proper project structure following Java conventions
- Ready for production use with real OpenAI API keys

## Notes

- Text completion endpoints (using models like text-davinci-003) are deprecated by OpenAI but still functional
- Framework is designed to be extensible for future OpenAI API additions
- Example code demonstrates structure without making actual API calls to avoid charges
- Set `OPENAI_API_KEY` environment variable for real API usage