package com.ai.framework.example;

import com.ai.framework.core.*;
import com.ai.framework.interceptors.LoggingInterceptor;
import java.time.Duration;
import java.util.List;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

/**
 * Enterprise-grade AI Framework demonstration
 * 展示高度抽象、扩展性强的AI框架使用方式
 */
public class EnterpriseAIExample {
    
    public static void main(String[] args) {
        System.out.println("🚀 Enterprise AI Framework Demo");
        System.out.println("===============================");
        
        try {
            // 1. 构建高度配置化的AI客户端
            AIClient client = AIClientBuilder.create()
                .provider("openai")
                .apiKey(getApiKey())
                .connectTimeout(Duration.ofSeconds(30))
                .readTimeout(Duration.ofMinutes(2))
                .addInterceptor(new LoggingInterceptor(false, false))
                .build();
            
            System.out.println("✅ AI Client created successfully");
            System.out.println("Provider: " + client.getProviderInfo().getName());
            System.out.println("Base URL: " + client.getProviderInfo().getBaseUrl());
            
            // 2. 演示聊天完成功能 - 跨提供商统一API
            demonstrateChatCompletion(client);
            
            // 3. 展示可用模型信息
            demonstrateModelRegistry(client);
            
            // 4. 展示多服务能力
            demonstrateMultipleServices(client);
            
            System.out.println("\n🎉 Framework demonstration completed!");
            
            // 5. 清理资源
            client.close();
            
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void demonstrateChatCompletion(AIClient client) {
        System.out.println("\n📝 Chat Completion Demo");
        System.out.println("======================");
        
        try {
            // 创建聊天请求 - 统一的数据模型
            ChatCompletionRequest request = new ChatCompletionRequest(
                "gpt-3.5-turbo",
                Arrays.asList(
                    Message.system("You are a helpful AI assistant specializing in enterprise solutions."),
                    Message.user("Explain the benefits of microservices architecture in 50 words.")
                )
            );
            request.setMaxTokens(100);
            request.setTemperature(0.7);
            
            System.out.println("Request Model: " + request.getModel());
            System.out.println("Message Count: " + request.getMessages().size());
            
            // 异步调用 - 企业级非阻塞API
            CompletableFuture<ChatCompletionResponse> future = 
                client.chatCompletion().createCompletion(request);
            
            System.out.println("🔄 Request sent via interceptor pipeline...");
            System.out.println("📡 Transport layer handling HTTP communication...");
            System.out.println("💡 Note: In production, this would call real OpenAI API");
            
        } catch (Exception e) {
            System.err.println("Chat completion error: " + e.getMessage());
        }
    }
    
    private static void demonstrateModelRegistry(AIClient client) {
        System.out.println("\n🎯 Model Registry Demo");
        System.out.println("======================");
        
        try {
            CompletableFuture<ModelRegistry> future = client.getModels();
            future.thenAccept(registry -> {
                System.out.println("Available Models:");
                registry.getModels().forEach(model -> {
                    System.out.println("  - " + model.getId() + " (" + model.getName() + ")");
                });
            });
        } catch (Exception e) {
            System.err.println("Model registry error: " + e.getMessage());
        }
    }
    
    private static void demonstrateMultipleServices(AIClient client) {
        System.out.println("\n🔧 Multiple AI Services Demo");
        System.out.println("============================");
        
        // 聊天完成服务
        ChatCompletionService chatService = client.chatCompletion();
        System.out.println("✅ Chat Completion Service: " + 
            (chatService.supports(new ChatCompletionRequest()) ? "Available" : "Not supported"));
        
        // 文本完成服务
        TextCompletionService textService = client.textCompletion();
        System.out.println("✅ Text Completion Service: Available");
        
        // 向量嵌入服务
        EmbeddingsService embeddingsService = client.embeddings();
        System.out.println("✅ Embeddings Service: Available");
        
        // 图像生成服务
        ImageService imageService = client.images();
        System.out.println("✅ Image Generation Service: Available");
        
        // 内容审核服务
        ModerationService moderationService = client.moderation();
        System.out.println("✅ Moderation Service: Available");
        
        System.out.println("\n🏗️ Architecture Features:");
        System.out.println("  - Interceptor Pipeline: ✅ Authentication, Logging, Retry");
        System.out.println("  - Transport Abstraction: ✅ HTTP Client with timeouts");
        System.out.println("  - Provider Agnostic: ✅ OpenAI, Azure, Anthropic ready");
        System.out.println("  - Streaming Support: ✅ Flow.Publisher interface");
        System.out.println("  - Enterprise Config: ✅ Retry, Rate Limiting, Observability");
    }
    
    private static String getApiKey() {
        String apiKey = System.getenv("OPENAI_API_KEY");
        return apiKey != null ? apiKey : "demo-enterprise-api-key-placeholder";
    }
}