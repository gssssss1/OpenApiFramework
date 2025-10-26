# 快速开始指南

## 5分钟上手 Java LLM Framework

### 1. 最简单的示例

```java
import com.ai.framework.core.*;
import java.util.Arrays;

public class SimpleExample {
    public static void main(String[] args) {
        // 创建客户端
        AIClient client = AIClientBuilder.create()
            .provider("openai")
            .apiKey("your-api-key-here")
            .build();
        
        // 创建请求
        ChatCompletionRequest request = new ChatCompletionRequest(
            "gpt-3.5-turbo",
            Arrays.asList(
                Message.user("Hello, AI!")
            )
        );
        
        // 发送请求
        client.chatCompletion()
            .createCompletion(request)
            .thenAccept(response -> {
                String reply = response.getChoices()
                    .get(0)
                    .getMessage()
                    .getContent();
                System.out.println("AI: " + reply);
            });
        
        // 关闭客户端
        client.close();
    }
}
```

### 2. 带配置的完整示例

```java
import com.ai.framework.core.*;
import com.ai.framework.interceptors.LoggingInterceptor;
import java.time.Duration;

AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey(System.getenv("OPENAI_API_KEY"))
    .connectTimeout(Duration.ofSeconds(30))
    .readTimeout(Duration.ofMinutes(2))
    .addInterceptor(new LoggingInterceptor())
    .build();

ChatCompletionRequest request = new ChatCompletionRequest(
    "gpt-3.5-turbo",
    Arrays.asList(
        Message.system("You are a helpful assistant."),
        Message.user("What is the capital of France?")
    )
);
request.setMaxTokens(100);
request.setTemperature(0.7);

CompletableFuture<ChatCompletionResponse> future = 
    client.chatCompletion().createCompletion(request);

future.thenAccept(response -> {
    System.out.println("Response: " + response);
}).get(); // 等待完成
```

### 3. 流式响应示例

```java
ChatCompletionRequest request = new ChatCompletionRequest(
    "gpt-3.5-turbo",
    Arrays.asList(Message.user("Tell me a story"))
);
request.setStream(true);

Flow.Publisher<ChatCompletionChunk> stream = 
    client.chatCompletion().createStreamingCompletion(request);

stream.subscribe(new Flow.Subscriber<ChatCompletionChunk>() {
    private Flow.Subscription subscription;
    
    @Override
    public void onSubscribe(Flow.Subscription subscription) {
        this.subscription = subscription;
        subscription.request(Long.MAX_VALUE);
    }

    @Override
    public void onNext(ChatCompletionChunk chunk) {
        if (chunk.getDelta() != null) {
            String content = chunk.getDelta().getContent();
            if (content != null) {
                System.out.print(content);
            }
        }
    }

    @Override
    public void onError(Throwable throwable) {
        System.err.println("Error: " + throwable.getMessage());
    }

    @Override
    public void onComplete() {
        System.out.println("\n[Stream Complete]");
    }
});
```

### 4. 工具调用示例

```java
// 定义天气查询工具
Tool weatherTool = Tool.function(
    "get_weather",
    "Get current weather in a location",
    Map.of(
        "type", "object",
        "properties", Map.of(
            "location", Map.of(
                "type", "string",
                "description", "City name"
            )
        ),
        "required", List.of("location")
    )
);

// 创建带工具的请求
ChatCompletionRequest request = new ChatCompletionRequest(
    "gpt-4",
    Arrays.asList(
        Message.user("What's the weather in Paris?")
    )
);
request.setTools(List.of(weatherTool));
request.setToolChoice(ToolChoice.auto());

// 处理响应
client.chatCompletion()
    .createCompletion(request)
    .thenAccept(response -> {
        List<ToolCall> toolCalls = response.getChoices()
            .get(0)
            .getMessage()
            .getToolCalls();
        
        if (toolCalls != null) {
            for (ToolCall call : toolCalls) {
                System.out.println("Tool: " + call.getFunction().getName());
                System.out.println("Args: " + call.getFunction().getArguments());
                // 执行实际的工具调用
                // ...
            }
        }
    });
```

### 5. 自定义拦截器

```java
public class TimingInterceptor implements Interceptor {
    
    @Override
    public CompletableFuture<TransportResponse> intercept(InterceptorChain chain) {
        long start = System.currentTimeMillis();
        
        return chain.proceed(chain.getRequest())
            .whenComplete((response, error) -> {
                long duration = System.currentTimeMillis() - start;
                System.out.println("Request took: " + duration + "ms");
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
    .addInterceptor(new TimingInterceptor())
    .build();
```

### 6. 环境变量配置

```bash
# 设置环境变量
export OPENAI_API_KEY="sk-your-api-key-here"
```

```java
// 从环境变量读取
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey(System.getenv("OPENAI_API_KEY"))
    .build();
```

### 7. 运行内置示例

```bash
# 企业级示例
mvn exec:java -Dexec.mainClass="com.ai.framework.example.EnterpriseAIExample"

# 工具调用示例
mvn exec:java -Dexec.mainClass="com.ai.framework.example.ToolCallingExample"

# 完整工具调用示例
mvn exec:java -Dexec.mainClass="com.ai.framework.example.ToolCallingCompleteExample"
```

## 常见问题

### Q: 如何设置超时时间？
```java
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-key")
    .connectTimeout(Duration.ofSeconds(30))
    .readTimeout(Duration.ofMinutes(2))
    .build();
```

### Q: 如何启用日志？
```java
AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-key")
    .addInterceptor(new LoggingInterceptor(true, true)) // 记录请求和响应体
    .build();
```

### Q: 如何处理错误？
```java
client.chatCompletion()
    .createCompletion(request)
    .thenAccept(response -> {
        // 处理成功响应
    })
    .exceptionally(error -> {
        System.err.println("Error: " + error.getMessage());
        error.printStackTrace();
        return null;
    });
```

### Q: 如何配置重试？
```java
FrameworkConfig config = DefaultFrameworkConfig.builder()
    .retryConfig(RetryConfig.builder()
        .maxAttempts(3)
        .initialDelay(Duration.ofSeconds(1))
        .backoffMultiplier(2.0)
        .build())
    .build();

AIClient client = AIClientBuilder.create()
    .provider("openai")
    .apiKey("your-key")
    .config(config)
    .build();
```

## 下一步

- 查看 [README.md](README.md) 了解完整文档
- 查看 [README_CN.md](README_CN.md) 了解中文文档
- 浏览 `src/main/java/com/ai/framework/example/` 下的示例代码
- 阅读架构设计了解扩展性

## 获取帮助

- GitHub Issues: 报告问题
- GitHub Discussions: 技术讨论
- 示例代码: 参考内置示例
