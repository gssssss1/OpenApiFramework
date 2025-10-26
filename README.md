# Java LLM Framework

[![Java Version](https://img.shields.io/badge/Java-17%2B-blue.svg)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.8%2B-red.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-Apache%202.0-green.svg)](LICENSE)

一个高度抽象、扩展性强的Java LLM调用框架，支持多种AI提供商（OpenAI、Azure OpenAI、Anthropic等）。

## 🚀 核心特性

### 架构特点
- **高度抽象**: 提供统一的API接口，屏蔽不同AI提供商的差异
- **扩展性强**: 基于插件化的拦截器链和服务提供者接口(SPI)设计
- **企业级**: 集成重试、限流、熔断、监控追踪等企业级能力
- **异步优先**: 基于CompletableFuture的非阻塞API设计
- **流式支持**: 使用Java Flow API实现真正的响应式流处理

### 功能服务
- **聊天完成 (Chat Completion)**: 支持GPT等对话模型
- **文本完成 (Text Completion)**: 支持传统文本生成模型
- **向量嵌入 (Embeddings)**: 支持文本向量化服务
- **图像生成 (Image Generation)**: 支持DALL-E等图像生成
- **内容审核 (Moderation)**: 支持内容安全检测
- **工具调用 (Tool Calling)**: 支持Function Calling和工具编排

## 📦 快速开始

### 环境要求
- Java 17 或更高版本
- Maven 3.8 或更高版本

### 安装依赖

在 `pom.xml` 中添加依赖：

```xml
<dependency>
    <groupId>com.openai</groupId>
    <artifactId>openai-java-framework</artifactId>
    <version>1.0.0</version>
</dependency>
```

### 基础使用

```java
import com.ai.framework.core.*;
import java.time.Duration;
import java.util.Arrays;

// 1. 创建AI客户端
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-api-key-here")
    .connectTimeout(Duration.ofSeconds(30))
    .readTimeout(Duration.ofMinutes(2))
    .build();

// 2. 创建聊天请求
ChatCompletionRequest request = new ChatCompletionRequest(
    "gpt-3.5-turbo",
    Arrays.asList(
        Message.system("You are a helpful assistant."),
        Message.user("Hello! How are you?")
    )
);
request.setMaxTokens(100);
request.setTemperature(0.7);

// 3. 发送请求（异步）
CompletableFuture<ChatCompletionResponse> future = 
    client.chatCompletion().createCompletion(request);

// 4. 处理响应
future.thenAccept(response -> {
    System.out.println("Response: " + response);
}).exceptionally(ex -> {
    System.err.println("Error: " + ex.getMessage());
    return null;
});

// 5. 关闭客户端
client.close();
```

### 流式响应

```java
ChatCompletionRequest request = new ChatCompletionRequest("gpt-3.5-turbo", messages);
request.setStream(true);

Flow.Publisher<ChatCompletionChunk> stream = 
    client.chatCompletion().createStreamingCompletion(request);

stream.subscribe(new Flow.Subscriber<ChatCompletionChunk>() {
    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }

    @Override
    public void onNext(ChatCompletionChunk chunk) {
        System.out.print(chunk.getDelta().getContent());
    }

    @Override
    public void onError(Throwable throwable) {
        System.err.println("Error: " + throwable.getMessage());
    }

    @Override
    public void onComplete() {
        System.out.println("\nStream completed!");
    }
});
```

## 🏗️ 架构设计

### 分层架构

```
┌─────────────────────────────────────────────────────────┐
│                    应用层 (Application)                   │
│                Example / Your Business Code              │
└─────────────────────────────────────────────────────────┘
                            │
┌─────────────────────────────────────────────────────────┐
│                    核心层 (Core)                          │
│  AIClient │ ChatCompletionService │ EmbeddingsService   │
│  ModelRegistry │ ToolOrchestrator │ ...                 │
└─────────────────────────────────────────────────────────┘
                            │
┌─────────────────────────────────────────────────────────┐
│                  拦截器层 (Interceptors)                  │
│  Authentication │ Logging │ Retry │ RateLimit │ Metrics │
└─────────────────────────────────────────────────────────┘
                            │
┌─────────────────────────────────────────────────────────┐
│                  传输层 (Transport)                       │
│         HttpTransportClient │ TransportConfig           │
└─────────────────────────────────────────────────────────┘
                            │
┌─────────────────────────────────────────────────────────┐
│                  提供商层 (Providers)                     │
│      OpenAI │ Azure OpenAI │ Anthropic │ Custom...      │
└─────────────────────────────────────────────────────────┘
```

### 核心组件

#### 1. AIClient - 统一客户端门面
```java
public interface AIClient extends AutoCloseable {
    ChatCompletionService chatCompletion();
    TextCompletionService textCompletion();
    EmbeddingsService embeddings();
    ImageService images();
    ModerationService moderation();
    CompletableFuture<ModelRegistry> getModels();
    ProviderInfo getProviderInfo();
}
```

#### 2. 拦截器链 - 可插拔的中间件
```java
public interface Interceptor {
    CompletableFuture<TransportResponse> intercept(InterceptorChain chain);
    int getOrder(); // 执行顺序
}
```

内置拦截器：
- **AuthenticationInterceptor**: 自动添加认证头
- **LoggingInterceptor**: 请求响应日志记录
- **RetryInterceptor**: 智能重试机制
- **MetricsInterceptor**: 性能指标收集

#### 3. 传输层 - HTTP通信抽象
```java
public interface TransportClient extends AutoCloseable {
    CompletableFuture<TransportResponse> execute(TransportRequest request);
    Flow.Publisher<TransportChunk> executeStream(TransportRequest request);
    TransportConfig getConfig();
}
```

#### 4. 配置管理 - 灵活的配置体系
```java
FrameworkConfig config = DefaultFrameworkConfig.builder()
    .retryConfig(RetryConfig.builder()
        .maxAttempts(3)
        .backoffMultiplier(2.0)
        .build())
    .rateLimitConfig(RateLimitConfig.builder()
        .requestsPerSecond(10)
        .build())
    .build();
```

## 🔧 高级特性

### 1. 工具调用 (Function Calling)

```java
// 定义工具
Tool weatherTool = Tool.function(
    "get_weather",
    "Get the current weather in a location",
    Map.of(
        "type", "object",
        "properties", Map.of(
            "location", Map.of("type", "string"),
            "unit", Map.of("type", "string", "enum", List.of("celsius", "fahrenheit"))
        ),
        "required", List.of("location")
    )
);

// 请求中包含工具
ChatCompletionRequest request = new ChatCompletionRequest("gpt-4", messages);
request.setTools(List.of(weatherTool));
request.setToolChoice(ToolChoice.auto());

// 处理工具调用响应
CompletableFuture<ChatCompletionResponse> future = 
    client.chatCompletion().createCompletion(request);

future.thenAccept(response -> {
    for (ToolCall toolCall : response.getToolCalls()) {
        if ("get_weather".equals(toolCall.getFunction().getName())) {
            // 执行实际的天气查询
            String result = getWeather(toolCall.getFunction().getArguments());
            // 继续对话...
        }
    }
});
```

### 2. 自定义拦截器

```java
public class CustomMetricsInterceptor implements Interceptor {
    
    @Override
    public CompletableFuture<TransportResponse> intercept(InterceptorChain chain) {
        long startTime = System.currentTimeMillis();
        
        return chain.proceed(chain.getRequest())
            .whenComplete((response, throwable) -> {
                long duration = System.currentTimeMillis() - startTime;
                recordMetric("request.duration", duration);
                recordMetric("request.status", response.getStatusCode());
            });
    }
    
    @Override
    public int getOrder() {
        return 500;
    }
}

// 使用自定义拦截器
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-key")
    .addInterceptor(new CustomMetricsInterceptor())
    .build();
```

### 3. 多提供商支持

```java
// OpenAI
AIClient openaiClient = AIClientBuilder.create()
    .provider("openai")
    .apiKey(System.getenv("OPENAI_API_KEY"))
    .build();

// Azure OpenAI (示例)
AIClient azureClient = AIClientBuilder.create()
    .provider("azure-openai")
    .credentials(new AzureCredentialsProvider(
        endpoint,
        apiKey,
        deployment
    ))
    .build();

// Anthropic (示例)
AIClient anthropicClient = AIClientBuilder.create()
    .provider("anthropic")
    .apiKey(System.getenv("ANTHROPIC_API_KEY"))
    .build();
```

### 4. 监控和可观测性

```java
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-key")
    .config(DefaultFrameworkConfig.builder()
        .observabilityConfig(ObservabilityConfig.builder()
            .metricsEnabled(true)
            .tracingEnabled(true)
            .loggingEnabled(true)
            .build())
        .build())
    .build();
```

框架集成了：
- **Micrometer**: 指标收集（QPS、延迟、错误率）
- **OpenTelemetry**: 分布式追踪
- **SLF4J**: 结构化日志

## 📖 示例项目

### 1. 企业级示例
```bash
mvn exec:java -Dexec.mainClass="com.ai.framework.example.EnterpriseAIExample"
```

### 2. 工具调用示例
```bash
mvn exec:java -Dexec.mainClass="com.ai.framework.example.ToolCallingExample"
```

### 3. 工具调用完整示例
```bash
mvn exec:java -Dexec.mainClass="com.ai.framework.example.ToolCallingCompleteExample"
```

## 🧪 测试

```bash
# 运行所有测试
mvn test

# 运行特定测试
mvn test -Dtest=ChatCompletionServiceTest
```

## 📝 项目结构

```
src/main/java/com/ai/framework/
├── core/                      # 核心服务和接口
│   ├── AIClient.java         # 主客户端接口
│   ├── AIClientBuilder.java  # 客户端构建器
│   ├── DefaultAIClient.java  # 默认实现
│   ├── ChatCompletionService.java
│   ├── TextCompletionService.java
│   ├── EmbeddingsService.java
│   ├── ImageService.java
│   ├── ModerationService.java
│   └── ...
├── transport/                # 传输层
│   ├── TransportClient.java
│   ├── HttpTransportClient.java
│   ├── TransportRequest.java
│   ├── TransportResponse.java
│   └── ...
├── interceptors/             # 拦截器
│   ├── Interceptor.java
│   ├── AuthenticationInterceptor.java
│   ├── LoggingInterceptor.java
│   ├── RetryInterceptor.java
│   └── ...
├── config/                   # 配置管理
│   ├── FrameworkConfig.java
│   ├── RetryConfig.java
│   ├── RateLimitConfig.java
│   ├── ObservabilityConfig.java
│   └── ...
└── example/                  # 示例代码
    ├── EnterpriseAIExample.java
    ├── ToolCallingExample.java
    └── ToolCallingCompleteExample.java
```

## 🔌 依赖管理

核心依赖：
- **Jackson 2.15.2**: JSON序列化/反序列化
- **Resilience4j 2.1.0**: 重试、熔断、限流
- **Micrometer 1.11.5**: 指标收集
- **OpenTelemetry 1.31.0**: 分布式追踪
- **SLF4J 2.0.9**: 日志门面

## 🤝 贡献指南

欢迎贡献代码、报告问题或提出新功能建议！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 📄 许可证

本项目采用 Apache License 2.0 许可证。详见 [LICENSE](LICENSE) 文件。

## 🌟 路线图

### v1.1.0 (计划中)
- [ ] 完整的SSE流式处理实现
- [ ] Resilience4j深度集成
- [ ] 完整的Metrics和Tracing实现
- [ ] Azure OpenAI适配器
- [ ] Anthropic Claude适配器

### v1.2.0 (计划中)
- [ ] 本地模型支持（Ollama等）
- [ ] 批量处理API
- [ ] 请求缓存机制
- [ ] 更丰富的配置选项

## 📞 联系方式

- Issues: [GitHub Issues](https://github.com/your-repo/issues)
- Discussions: [GitHub Discussions](https://github.com/your-repo/discussions)

## 🙏 致谢

感谢所有为这个项目做出贡献的开发者！

---

**注意**: 本框架目前处于积极开发阶段，API可能会有变化。建议在生产环境使用前充分测试。
