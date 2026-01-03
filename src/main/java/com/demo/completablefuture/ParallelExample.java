package com.demo.completablefuture;// ============================================
// FILE 3: ParallelExample.java
// Shows PARALLEL execution (FAST)
// ============================================

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.time.Instant;
import java.time.Duration;

public class ParallelExample {
    
    public static void main(String[] args) {
        System.out.println("=== PARALLEL APPROACH ===");
        System.out.println("All API calls start simultaneously\n");
        
        Instant start = Instant.now();
        
        // Start all 3 requests at the SAME TIME (non-blocking)
        System.out.println("Starting all requests...");
        CompletableFuture<String> userFuture = ApiClient.getUserAsync(1);
        CompletableFuture<String> postFuture = ApiClient.getPostAsync(1);
        CompletableFuture<String> commentFuture = ApiClient.getCommentAsync(1);
        
        System.out.println("All requests started! Main thread is free.\n");
        
        // Wait for all to complete
        CompletableFuture<Void> allOf = CompletableFuture.allOf(
            userFuture, postFuture, commentFuture
        );
        
        allOf.thenRun(() -> {
            try {
                String user = userFuture.get();
                String post = postFuture.get();
                String comment = commentFuture.get();
                
                System.out.println("✓ User received: " + user.substring(0, 50) + "...");
                System.out.println("✓ Post received: " + post.substring(0, 50) + "...");
                System.out.println("✓ Comment received: " + comment.substring(0, 50) + "...\n");
                
                Duration duration = Duration.between(start, Instant.now());
                System.out.println("⏱ Total time: " + duration.toMillis() + "ms");
                System.out.println("✅ Success: Took ~1 second (parallel, non-blocking)");
                
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }).join(); // Wait for completion
    }
}