package com.ai.framework.example;

import com.ai.framework.core.*;
import com.ai.framework.interceptors.LoggingInterceptor;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Comprehensive example demonstrating OpenAI tool calling functionality
 */
public class ToolCallingExample {
    
    public static void main(String[] args) {
        System.out.println("🔧 OpenAI Tool Calling Demo");
        System.out.println("===========================");
        
        try {
            // 1. Create AI client with tool support
            AIClient client = createClientWithTools();
            
            // 2. Set up tool executor with functions
            ToolExecutor toolExecutor = setupToolExecutor();
            
            // 3. Create tool call handler
            ToolCallHandler toolHandler = new ToolCallHandler(client.chatCompletion(), toolExecutor);
            
            // 4. Demonstrate different tool calling scenarios
            demonstrateWeatherFunction(toolHandler);
            demonstrateCalculator(toolHandler);
            demonstrateMultipleTools(toolHandler);
            
            System.out.println("\n✅ Tool calling demonstration completed!");
            client.close();
            
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static AIClient createClientWithTools() {
        System.out.println("📱 Creating AI client with tool support...");
        
        return AIClientBuilder.create()
            .provider("openai")
            .apiKey(getApiKey())
            .connectTimeout(Duration.ofSeconds(30))
            .addInterceptor(new LoggingInterceptor(false, false))
            .build();
    }
    
    private static ToolExecutor setupToolExecutor() {
        System.out.println("⚙️  Setting up tool executor with functions...");
        
        ToolExecutor.DefaultToolExecutor executor = new ToolExecutor.DefaultToolExecutor();
        
        // Register weather function
        executor.registerFunction("get_current_weather", args -> {
            String location = (String) args.get("location");
            String unit = (String) args.getOrDefault("unit", "fahrenheit");
            
            return Map.of(
                "location", location,
                "temperature", unit.equals("celsius") ? "22°C" : "72°F",
                "condition", "Sunny",
                "humidity", "45%",
                "description", "Beautiful sunny day in " + location
            );
        });
        
        // Register calculator function
        executor.registerFunction("calculate", args -> {
            String expression = (String) args.get("expression");
            try {
                // Simple calculator (in real app, use a proper math parser)
                double result = evaluateSimpleExpression(expression);
                return Map.of(
                    "expression", expression,
                    "result", result,
                    "formatted", expression + " = " + result
                );
            } catch (Exception e) {
                return Map.of("error", "Invalid expression: " + expression);
            }
        });
        
        // Register email function (mock)
        executor.registerFunction("send_email", args -> {
            String to = (String) args.get("to");
            String subject = (String) args.get("subject");
            String body = (String) args.get("body");
            
            return Map.of(
                "status", "sent",
                "message_id", "msg_" + System.currentTimeMillis(),
                "to", to,
                "subject", subject,
                "sent_at", java.time.Instant.now().toString()
            );
        });
        
        return executor;
    }
    
    private static void demonstrateWeatherFunction(ToolCallHandler toolHandler) {
        System.out.println("\n🌤️ Weather Function Demo");
        System.out.println("=========================");
        
        try {
            // Create request with weather tool
            ChatCompletionRequest request = new ChatCompletionRequest(
                "gpt-3.5-turbo",
                Arrays.asList(
                    Message.system("You are a helpful weather assistant. Use the weather function to get current conditions."),
                    Message.user("What's the weather like in San Francisco?")
                )
            );
            
            // Add weather tool
            request.setTools(Arrays.asList(Tool.function(ToolUtils.weatherFunction())));
            request.setToolChoice(ToolChoice.auto());
            request.setMaxTokens(200);
            
            System.out.println("📤 Sending request with weather tool...");
            System.out.println("User: What's the weather like in San Francisco?");
            
            // This would call the weather function and return a complete response
            CompletableFuture<ChatCompletionResponse> future = toolHandler.chatWithTools(request);
            System.out.println("🔄 Tool execution pipeline: Request → Function Call → Response");
            System.out.println("💡 Note: In production, this would call real weather APIs");
            
        } catch (Exception e) {
            System.err.println("Weather demo error: " + e.getMessage());
        }
    }
    
    private static void demonstrateCalculator(ToolCallHandler toolHandler) {
        System.out.println("\n🧮 Calculator Function Demo");
        System.out.println("============================");
        
        try {
            ChatCompletionRequest request = new ChatCompletionRequest(
                "gpt-3.5-turbo",
                Arrays.asList(
                    Message.system("You are a math assistant. Use the calculator function for mathematical computations."),
                    Message.user("What is 15 * 7 + 23?")
                )
            );
            
            request.setTools(Arrays.asList(Tool.function(ToolUtils.calculatorFunction())));
            request.setToolChoice(ToolChoice.auto());
            
            System.out.println("📤 Sending request with calculator tool...");
            System.out.println("User: What is 15 * 7 + 23?");
            System.out.println("🔄 Tool will execute: calculate('15 * 7 + 23')");
            
        } catch (Exception e) {
            System.err.println("Calculator demo error: " + e.getMessage());
        }
    }
    
    private static void demonstrateMultipleTools(ToolCallHandler toolHandler) {
        System.out.println("\n🔧 Multiple Tools Demo");
        System.out.println("======================");
        
        try {
            ChatCompletionRequest request = new ChatCompletionRequest(
                "gpt-3.5-turbo",
                Arrays.asList(
                    Message.system("You are a helpful assistant with access to weather, calculator, and email functions."),
                    Message.user("Check the weather in Tokyo, calculate 25% of 80, and draft an email about the results.")
                )
            );
            
            // Add multiple tools
            request.setTools(Arrays.asList(
                Tool.function(ToolUtils.weatherFunction()),
                Tool.function(ToolUtils.calculatorFunction()),
                Tool.function(ToolUtils.emailFunction())
            ));
            
            request.setToolChoice(ToolChoice.auto());
            request.setParallelToolCalls(true); // Enable parallel execution
            
            System.out.println("📤 Sending request with multiple tools...");
            System.out.println("User: Check the weather in Tokyo, calculate 25% of 80, and draft an email about the results.");
            System.out.println("🔄 May execute multiple tools in parallel");
            
        } catch (Exception e) {
            System.err.println("Multiple tools demo error: " + e.getMessage());
        }
    }
    
    // Simple expression evaluator (for demo purposes)
    private static double evaluateSimpleExpression(String expression) {
        // Remove spaces and handle basic operations
        expression = expression.replaceAll("\\s+", "");
        
        // This is a very basic evaluator - in production use a proper math parser
        if (expression.contains("+")) {
            String[] parts = expression.split("\\+");
            return Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]);
        } else if (expression.contains("-")) {
            String[] parts = expression.split("-");
            return Double.parseDouble(parts[0]) - Double.parseDouble(parts[1]);
        } else if (expression.contains("*")) {
            String[] parts = expression.split("\\*");
            return Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]);
        } else if (expression.contains("/")) {
            String[] parts = expression.split("/");
            return Double.parseDouble(parts[0]) / Double.parseDouble(parts[1]);
        } else {
            return Double.parseDouble(expression);
        }
    }
    
    private static String getApiKey() {
        String apiKey = System.getenv("OPENAI_API_KEY");
        return apiKey != null ? apiKey : "demo-tool-calling-api-key-placeholder";
    }
}