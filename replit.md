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

### Phase 1: Basic Framework ✅
- ✅ Created simple OpenAI client with basic HTTP functionality
- ✅ Added JSON handling and basic request/response models

### Phase 2: Enterprise Architecture Redesign ✅
- ✅ **Completely redesigned to enterprise-grade architecture based on user feedback**
- ✅ **High abstraction with strong extensibility ("高度抽象，扩展性强")**
- ✅ Created core service abstractions (AIClient, ChatCompletionService, TextCompletionService, EmbeddingsService, ImageService, ModerationService)
- ✅ Implemented transport layer abstraction with interceptor pipeline
- ✅ Added comprehensive configuration management and builder pattern
- ✅ Integrated enterprise dependencies (Resilience4j, Micrometer, OpenTelemetry)
- ✅ Created 40+ framework classes with full enterprise architecture
- ✅ Implemented multi-provider support structure with plugin system
- ✅ Added streaming support with Flow.Publisher interface
- ✅ Created comprehensive enterprise example demonstrating new architecture

## Project Status

**Status**: ✅ Enterprise Framework Core Complete
- **Framework successfully compiles and runs with sophisticated architecture**
- **High abstraction achieved with clean separation of concerns**
- **Strong extensibility through interceptor chains and provider plugins**
- **Multi-service capability support (chat, text, embeddings, images, moderation)**
- **Enterprise patterns implemented (builder, interceptors, async APIs, DI support)**
- **Transport layer abstraction with HTTP client implementation**
- **Ready for extending with real streaming, resilience integration, and observability**

### Next Phase (Future Enhancements)
- Real SSE streaming implementation with backpressure handling
- Wire Resilience4j retry/circuit breaker into execution pipeline  
- Implement Micrometer metrics and OpenTelemetry tracing
- Complete multi-provider SPI with OpenAI/Azure/Anthropic implementations
- Add comprehensive error mapping and provider-specific translations

## Notes

- Text completion endpoints (using models like text-davinci-003) are deprecated by OpenAI but still functional
- Framework is designed to be extensible for future OpenAI API additions
- Example code demonstrates structure without making actual API calls to avoid charges
- Set `OPENAI_API_KEY` environment variable for real API usage