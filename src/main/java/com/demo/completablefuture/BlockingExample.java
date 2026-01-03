package com.demo.completablefuture;

// ============================================
// FILE 2: BlockingExample.java
// Shows the BLOCKING approach (SLOW)
// ============================================

import java.time.Instant;
import java.time.Duration;

public class BlockingExample {
    
    public static void main(String[] args) {
        System.out.println("=== BLOCKING APPROACH ===");
        System.out.println("Each API call blocks until complete\n");
        
        Instant start = Instant.now();
        
        try {
            // Call 1 - Main thread BLOCKS for ~1 second
            System.out.println("Fetching user...");
            String user = ApiClient.getUserBlocking(1);
            System.out.println("✓ User received: " + user.substring(0, 50) + "...\n");
            
            // Call 2 - Main thread BLOCKS for another ~1 second
            System.out.println("Fetching post...");
            String post = ApiClient.getPostBlocking(1);
            System.out.println("✓ Post received: " + post.substring(0, 50) + "...\n");
            
            // Call 3 - Main thread BLOCKS for another ~1 second
            System.out.println("Fetching comment...");
            String comment = ApiClient.getCommentBlocking(1);
            System.out.println("✓ Comment received: " + comment.substring(0, 50) + "...\n");
            
            Duration duration = Duration.between(start, Instant.now());
            System.out.println("⏱ Total time: " + duration.toMillis() + "ms");
            System.out.println("❌ Problem: Took ~3 seconds (sequential, blocking)");
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
