# Java LLM 调用框架

一个企业级的Java LLM调用框架，高度抽象，扩展性强，支持多种AI提供商。

## ✨ 特性

- 🎯 **高度抽象** - 统一的API接口，屏蔽不同AI提供商的实现差异
- 🔌 **扩展性强** - 插件化的拦截器链和服务提供者接口设计
- 🏢 **企业级** - 内置重试、限流、熔断、监控等企业级特性
- ⚡ **异步优先** - 基于CompletableFuture的非阻塞设计
- 🌊 **流式支持** - Java Flow API实现真正的响应式流处理

## 🚀 快速开始

### 1. 环境准备

- Java 17+
- Maven 3.8+

### 2. 添加依赖

```xml
<dependency>
    <groupId>com.openai</groupId>
    <artifactId>openai-java-framework</artifactId>
    <version>1.0.0</version>
</dependency>
```

### 3. 简单示例

```java
// 创建客户端
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-api-key")
    .build();

// 创建请求
ChatCompletionRequest request = new ChatCompletionRequest(
    "gpt-3.5-turbo",
    Arrays.asList(
        Message.system("你是一个有帮助的AI助手"),
        Message.user("介绍一下你自己")
    )
);

// 异步调用
CompletableFuture<ChatCompletionResponse> future = 
    client.chatCompletion().createCompletion(request);

// 处理结果
future.thenAccept(response -> {
    System.out.println(response);
});
```

## 🏗️ 架构设计

### 分层结构

```
应用层 (Application Layer)
    ↓
核心服务层 (Core Service Layer)
    ↓
拦截器层 (Interceptor Layer)
    ↓
传输层 (Transport Layer)
    ↓
提供商层 (Provider Layer)
```

### 核心组件

#### 1. AIClient - 统一客户端

```java
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("sk-...")
    .connectTimeout(Duration.ofSeconds(30))
    .addInterceptor(new LoggingInterceptor())
    .build();
```

#### 2. 服务接口

- **ChatCompletionService** - 聊天对话服务
- **TextCompletionService** - 文本补全服务
- **EmbeddingsService** - 向量嵌入服务
- **ImageService** - 图像生成服务
- **ModerationService** - 内容审核服务

#### 3. 拦截器链

内置拦截器：
- **AuthenticationInterceptor** - 自动添加认证
- **LoggingInterceptor** - 请求日志记录
- **RetryInterceptor** - 智能重试
- **MetricsInterceptor** - 性能监控

#### 4. 传输层

基于Java 11+ HttpClient实现，支持：
- HTTP/2
- 连接池
- 超时控制
- 流式传输

## 📖 使用示例

### 聊天对话

```java
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-api-key")
    .build();

ChatCompletionRequest request = new ChatCompletionRequest(
    "gpt-3.5-turbo",
    Arrays.asList(
        Message.system("你是一个专业的编程助手"),
        Message.user("用Java实现快速排序")
    )
);
request.setMaxTokens(500);
request.setTemperature(0.7);

CompletableFuture<ChatCompletionResponse> future = 
    client.chatCompletion().createCompletion(request);

future.thenAccept(response -> {
    String content = response.getChoices().get(0).getMessage().getContent();
    System.out.println("AI回复: " + content);
}).exceptionally(ex -> {
    System.err.println("错误: " + ex.getMessage());
    return null;
});
```

### 流式响应

```java
ChatCompletionRequest request = new ChatCompletionRequest(
    "gpt-3.5-turbo", 
    messages
);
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
        String delta = chunk.getDelta().getContent();
        System.out.print(delta);
    }

    @Override
    public void onError(Throwable throwable) {
        System.err.println("错误: " + throwable.getMessage());
    }

    @Override
    public void onComplete() {
        System.out.println("\n流式响应完成");
    }
});
```

### 工具调用 (Function Calling)

```java
// 定义工具
Tool weatherTool = Tool.function(
    "get_weather",
    "获取指定城市的天气信息",
    Map.of(
        "type", "object",
        "properties", Map.of(
            "city", Map.of("type", "string", "description", "城市名称"),
            "unit", Map.of("type", "string", "enum", List.of("celsius", "fahrenheit"))
        ),
        "required", List.of("city")
    )
);

// 包含工具的请求
ChatCompletionRequest request = new ChatCompletionRequest(
    "gpt-4",
    Arrays.asList(Message.user("北京今天天气怎么样？"))
);
request.setTools(List.of(weatherTool));
request.setToolChoice(ToolChoice.auto());

// 处理工具调用
CompletableFuture<ChatCompletionResponse> future = 
    client.chatCompletion().createCompletion(request);

future.thenAccept(response -> {
    for (ToolCall toolCall : response.getToolCalls()) {
        if ("get_weather".equals(toolCall.getFunction().getName())) {
            // 解析参数
            Map<String, Object> args = parseArguments(
                toolCall.getFunction().getArguments()
            );
            
            // 执行实际的天气查询
            String weatherResult = getWeather(
                (String) args.get("city")
            );
            
            // 继续对话，返回工具结果
            // ...
        }
    }
});
```

### 自定义拦截器

```java
public class CustomLoggingInterceptor implements Interceptor {
    
    @Override
    public CompletableFuture<TransportResponse> intercept(InterceptorChain chain) {
        TransportRequest request = chain.getRequest();
        
        // 请求前日志
        System.out.println("发送请求: " + request.getUri());
        long startTime = System.currentTimeMillis();
        
        return chain.proceed(request)
            .whenComplete((response, throwable) -> {
                long duration = System.currentTimeMillis() - startTime;
                
                if (throwable != null) {
                    System.err.println("请求失败: " + throwable.getMessage());
                } else {
                    System.out.println(
                        "请求成功: 耗时 " + duration + "ms, " +
                        "状态码 " + response.getStatusCode()
                    );
                }
            });
    }
    
    @Override
    public int getOrder() {
        return 200; // 执行顺序
    }
}

// 使用自定义拦截器
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-key")
    .addInterceptor(new CustomLoggingInterceptor())
    .build();
```

### 配置管理

```java
// 详细配置
FrameworkConfig config = DefaultFrameworkConfig.builder()
    // 重试配置
    .retryConfig(RetryConfig.builder()
        .maxAttempts(3)
        .initialDelay(Duration.ofSeconds(1))
        .maxDelay(Duration.ofSeconds(30))
        .backoffMultiplier(2.0)
        .retryableStatuses(Set.of(429, 500, 502, 503, 504))
        .build())
    // 限流配置
    .rateLimitConfig(RateLimitConfig.builder()
        .requestsPerSecond(10)
        .burstCapacity(20)
        .build())
    // 可观测性配置
    .observabilityConfig(ObservabilityConfig.builder()
        .metricsEnabled(true)
        .tracingEnabled(true)
        .loggingEnabled(true)
        .build())
    .build();

AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-key")
    .config(config)
    .build();
```

## 🔧 高级特性

### 多提供商支持

```java
// OpenAI
AIClient openai = AIClientBuilder.create()
    .provider("openai")
    .apiKey(System.getenv("OPENAI_API_KEY"))
    .build();

// Azure OpenAI (计划支持)
AIClient azure = AIClientBuilder.create()
    .provider("azure-openai")
    .credentials(new AzureCredentialsProvider(endpoint, key, deployment))
    .build();

// Anthropic (计划支持)
AIClient anthropic = AIClientBuilder.create()
    .provider("anthropic")
    .apiKey(System.getenv("ANTHROPIC_API_KEY"))
    .build();
```

### 监控和可观测性

框架集成了企业级监控能力：

1. **Metrics (指标)** - 使用Micrometer收集
   - 请求QPS
   - 响应延迟
   - 错误率
   - 令牌使用量

2. **Tracing (追踪)** - 使用OpenTelemetry
   - 分布式追踪
   - 请求链路分析
   - 性能瓶颈定位

3. **Logging (日志)** - 使用SLF4J
   - 结构化日志
   - 请求响应日志
   - 错误堆栈追踪

## 📂 项目结构

```
src/main/java/com/ai/framework/
├── core/                      # 核心服务
│   ├── AIClient.java
│   ├── AIClientBuilder.java
│   ├── DefaultAIClient.java
│   ├── ChatCompletionService.java
│   ├── EmbeddingsService.java
│   └── ...
├── transport/                 # 传输层
│   ├── TransportClient.java
│   ├── HttpTransportClient.java
│   └── ...
├── interceptors/              # 拦截器
│   ├── Interceptor.java
│   ├── AuthenticationInterceptor.java
│   ├── LoggingInterceptor.java
│   └── ...
├── config/                    # 配置
│   ├── FrameworkConfig.java
│   ├── RetryConfig.java
│   └── ...
└── example/                   # 示例
    ├── EnterpriseAIExample.java
    ├── ToolCallingExample.java
    └── ...
```

## 🧪 运行示例

```bash
# 企业级示例
mvn exec:java -Dexec.mainClass="com.ai.framework.example.EnterpriseAIExample"

# 工具调用示例
mvn exec:java -Dexec.mainClass="com.ai.framework.example.ToolCallingExample"

# 完整工具调用示例
mvn exec:java -Dexec.mainClass="com.ai.framework.example.ToolCallingCompleteExample"
```

## 🧪 运行测试

```bash
# 编译项目
mvn clean compile

# 运行测试
mvn test

# 打包
mvn package
```

## 📦 依赖

- **Jackson 2.15.2** - JSON处理
- **Resilience4j 2.1.0** - 重试、熔断、限流
- **Micrometer 1.11.5** - 指标收集
- **OpenTelemetry 1.31.0** - 分布式追踪
- **SLF4J 2.0.9** - 日志

## 🗺️ 开发路线

### v1.0.0 (当前版本)
- ✅ 核心架构设计
- ✅ OpenAI API支持
- ✅ 拦截器链
- ✅ 异步API
- ✅ 流式响应基础
- ✅ 工具调用支持

### v1.1.0 (计划中)
- [ ] 完整的SSE流式实现
- [ ] Resilience4j深度集成
- [ ] 完整的Metrics和Tracing
- [ ] Azure OpenAI适配器
- [ ] Anthropic Claude适配器

### v1.2.0 (计划中)
- [ ] 本地模型支持 (Ollama)
- [ ] 批量处理API
- [ ] 请求缓存
- [ ] 更多配置选项

## 🤝 贡献

欢迎提交Issue和Pull Request！

## 📄 许可证

Apache License 2.0

## 💬 联系

- Issues: [GitHub Issues](https://github.com/your-repo/issues)
- Discussions: [GitHub Discussions](https://github.com/your-repo/discussions)

---

**提示**: 本框架正在积极开发中，欢迎反馈和贡献！
