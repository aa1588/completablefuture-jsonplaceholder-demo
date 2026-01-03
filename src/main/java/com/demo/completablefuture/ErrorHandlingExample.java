package com.demo.completablefuture;// ============================================
// FILE 5: ErrorHandlingExample.java
// Shows ERROR HANDLING with fallback values
// ============================================

import java.util.concurrent.CompletableFuture;

public class ErrorHandlingExample {
    
    public static void main(String[] args) {
        System.out.println("=== ERROR HANDLING ===\n");
        
        // Example 1: Using exceptionally() for fallback
        System.out.println("1. Fetching non-existent user (id: 99999)...");
        ApiClient.getUserAsync(99999)
            .thenApply(user -> {
                System.out.println("Success: " + user);
                return user;
            })
            .exceptionally(ex -> {
                System.out.println("❌ Error caught: Request failed");
                System.out.println("✓ Using fallback value\n");
                return "{\"id\": 0, \"name\": \"Guest User\"}";
            })
            .thenAccept(result -> {
                System.out.println("Final result: " + result + "\n");
            })
            .join();
        
        
        // Example 2: Using handle() for both success and error
        System.out.println("2. Using handle() for comprehensive error handling...");
        CompletableFuture<String> future = ApiClient.getUserAsync(1)
            .handle((result, exception) -> {
                if (exception != null) {
                    System.out.println("❌ Error occurred: " + exception.getMessage());
                    return "{\"error\": \"Service unavailable\"}";
                } else {
                    System.out.println("✓ Success!");
                    return result;
                }
            });
        
        String result = future.join();
        System.out.println("Result: " + result.substring(0, 50) + "...\n");
        
        
        // Example 3: Timeout handling
        System.out.println("3. With timeout (2 seconds)...");
        ApiClient.getUserAsync(1)
            .orTimeout(2, java.util.concurrent.TimeUnit.SECONDS)
            .thenAccept(user -> {
                System.out.println("✓ Received within timeout");
            })
            .exceptionally(ex -> {
                System.out.println("❌ Request timed out!");
                return null;
            })
            .join();
        
        System.out.println("\n✅ All error handling examples complete!");
    }
}
