package com.ai.framework.core;

import com.ai.framework.config.FrameworkConfig;
import com.ai.framework.config.CredentialsProvider;
import com.ai.framework.config.DefaultFrameworkConfig;
import com.ai.framework.config.TransportConfig;
import com.ai.framework.interceptors.Interceptor;
import com.ai.framework.interceptors.AuthenticationInterceptor;
import com.ai.framework.transport.TransportClient;
import com.ai.framework.transport.HttpTransportClient;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;

/**
 * Builder for creating AIClient instances with fluent configuration
 */
public class AIClientBuilder {
    
    private String providerName;
    private CredentialsProvider credentialsProvider;
    private TransportClient transportClient;
    private FrameworkConfig frameworkConfig;
    private List<Interceptor> interceptors = new ArrayList<>();
    private Duration connectTimeout;
    private Duration readTimeout;
    private boolean metricsEnabled = true;
    private boolean tracingEnabled = true;
    
    public AIClientBuilder() {}
    
    public static AIClientBuilder create() {
        return new AIClientBuilder();
    }
    
    public AIClientBuilder provider(String providerName) {
        this.providerName = providerName;
        return this;
    }
    
    public AIClientBuilder credentials(CredentialsProvider credentialsProvider) {
        this.credentialsProvider = credentialsProvider;
        return this;
    }
    
    public AIClientBuilder apiKey(String apiKey) {
        this.credentialsProvider = new SimpleCredentialsProvider(apiKey);
        return this;
    }
    
    public AIClientBuilder transport(TransportClient transportClient) {
        this.transportClient = transportClient;
        return this;
    }
    
    public AIClientBuilder config(FrameworkConfig frameworkConfig) {
        this.frameworkConfig = frameworkConfig;
        return this;
    }
    
    public AIClientBuilder addInterceptor(Interceptor interceptor) {
        this.interceptors.add(interceptor);
        return this;
    }
    
    public AIClientBuilder connectTimeout(Duration timeout) {
        this.connectTimeout = timeout;
        return this;
    }
    
    public AIClientBuilder readTimeout(Duration timeout) {
        this.readTimeout = timeout;
        return this;
    }
    
    public AIClientBuilder disableMetrics() {
        this.metricsEnabled = false;
        return this;
    }
    
    public AIClientBuilder disableTracing() {
        this.tracingEnabled = false;
        return this;
    }
    
    public AIClient build() {
        // Set defaults if not provided
        if (frameworkConfig == null) {
            frameworkConfig = new DefaultFrameworkConfig();
        }
        
        if (transportClient == null) {
            TransportConfig transportConfig = frameworkConfig.getTransportConfig();
            if (connectTimeout != null) {
                transportConfig.setConnectTimeout(connectTimeout);
            }
            if (readTimeout != null) {
                transportConfig.setReadTimeout(readTimeout);
            }
            transportClient = new HttpTransportClient(transportConfig);
        }
        
        if (credentialsProvider != null && credentialsProvider.getApiKey().isPresent()) {
            interceptors.add(0, new AuthenticationInterceptor(credentialsProvider));
        }
        
        // Sort interceptors by order
        interceptors.sort((a, b) -> Integer.compare(a.getOrder(), b.getOrder()));
        
        // Create provider info
        ProviderInfo providerInfo = new ProviderInfo();
        providerInfo.setName(providerName != null ? providerName : "default");
        providerInfo.setVersion("1.0.0");
        providerInfo.setBaseUrl("https://api.openai.com/v1");
        providerInfo.setSupportsStreaming(true);
        
        return new DefaultAIClient(providerInfo, transportClient, interceptors, frameworkConfig);
    }
    
    // Simple credentials provider for API keys
    private static class SimpleCredentialsProvider implements CredentialsProvider {
        private final String apiKey;
        
        public SimpleCredentialsProvider(String apiKey) {
            this.apiKey = apiKey;
        }
        
        @Override
        public java.util.Optional<String> getApiKey() {
            return java.util.Optional.ofNullable(apiKey);
        }
        
        @Override
        public java.util.Optional<String> getBearerToken() {
            return java.util.Optional.empty();
        }
        
        @Override
        public java.util.Map<String, String> getAuthHeaders() {
            return java.util.Map.of();
        }
        
        @Override
        public void refreshCredentials() {
            // No-op for simple API key
        }
    }
}