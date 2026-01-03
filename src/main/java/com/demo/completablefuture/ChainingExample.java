package com.demo.completablefuture;// ============================================
// FILE 4: ChainingExample.java
// Shows CHAINING dependent API calls
// ============================================

public class ChainingExample {
    
    public static void main(String[] args) {
        System.out.println("=== CHAINING APPROACH ===");
        System.out.println("Each request depends on the previous one\n");
        
        // Fetch user -> then fetch their posts -> then fetch comments
        ApiClient.getUserAsync(1)
            .thenCompose(user -> {
                // Got user, extract name
                String name = extractName(user);
                System.out.println("✓ Got user: " + name);
                System.out.println("Now fetching posts by this user...\n");
                
                // Now fetch posts for this user
                return ApiClient.getPostsByUserAsync(1);
            })
            .thenCompose(posts -> {
                System.out.println("✓ Got " + countPosts(posts) + " posts");
                System.out.println("Now fetching comments...\n");
                
                // Now fetch comments for first post
                return ApiClient.getCommentAsync(1);
            })
            .thenAccept(comment -> {
                System.out.println("✓ Got comment: " + comment.substring(0, 80) + "...\n");
                System.out.println("✅ Chain complete!");
            })
            .exceptionally(ex -> {
                System.err.println("❌ Error in chain: " + ex.getMessage());
                return null;
            })
            .join(); // Wait for completion
    }
    
    private static String extractName(String json) {
        int start = json.indexOf("\"name\":\"") + 8;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
    
    private static int countPosts(String json) {
        return json.split("\"id\":").length - 1;
    }
}
