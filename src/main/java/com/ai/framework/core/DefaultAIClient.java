package com.ai.framework.core;

import com.ai.framework.transport.TransportClient;
import com.ai.framework.interceptors.Interceptor;
import com.ai.framework.interceptors.DefaultInterceptorChain;
import com.ai.framework.config.FrameworkConfig;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Default implementation of AIClient
 */
public class DefaultAIClient implements AIClient {
    
    private final ProviderInfo providerInfo;
    private final TransportClient transportClient;
    private final List<Interceptor> interceptors;
    private final FrameworkConfig config;
    private final ChatCompletionService chatCompletionService;
    private final TextCompletionService textCompletionService;
    private final EmbeddingsService embeddingsService;
    private final ImageService imageService;
    private final ModerationService moderationService;
    
    public DefaultAIClient(ProviderInfo providerInfo, TransportClient transportClient, 
                          List<Interceptor> interceptors, FrameworkConfig config) {
        this.providerInfo = providerInfo;
        this.transportClient = transportClient;
        this.interceptors = interceptors;
        this.config = config;
        
        // Initialize services - in a real implementation these would be provider-specific
        this.chatCompletionService = new DefaultChatCompletionService(this);
        this.textCompletionService = new DefaultTextCompletionService(this);
        this.embeddingsService = new DefaultEmbeddingsService(this);
        this.imageService = new DefaultImageService(this);
        this.moderationService = new DefaultModerationService(this);
    }
    
    @Override
    public ChatCompletionService chatCompletion() {
        return chatCompletionService;
    }
    
    @Override
    public TextCompletionService textCompletion() {
        return textCompletionService;
    }
    
    @Override
    public EmbeddingsService embeddings() {
        return embeddingsService;
    }
    
    @Override
    public ImageService images() {
        return imageService;
    }
    
    @Override
    public ModerationService moderation() {
        return moderationService;
    }
    
    @Override
    public CompletableFuture<ModelRegistry> getModels() {
        // In a real implementation, this would fetch models from the provider
        return CompletableFuture.completedFuture(
            new ModelRegistry(List.of(
                new ModelInfo("gpt-3.5-turbo", "GPT-3.5 Turbo", providerInfo.getName()),
                new ModelInfo("gpt-4", "GPT-4", providerInfo.getName())
            ))
        );
    }
    
    @Override
    public ProviderInfo getProviderInfo() {
        return providerInfo;
    }
    
    @Override
    public void close() {
        try {
            transportClient.close();
        } catch (Exception e) {
            // Log error in real implementation
        }
    }
    
    // Package-private method for services to access transport
    TransportClient getTransportClient() {
        return transportClient;
    }
    
    List<Interceptor> getInterceptors() {
        return interceptors;
    }
    
    FrameworkConfig getConfig() {
        return config;
    }
}