package com.demo.completablefuture;// ============================================
// FILE 6: CallbacksExample.java
// Shows NON-BLOCKING callbacks (main thread continues)
// ============================================

public class CallbacksExample {
    
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== CALLBACKS (NON-BLOCKING) ===\n");
        
        System.out.println("Starting async request...");
        
        // Start async request with callback
        ApiClient.getUserAsync(1)
            .thenApply(user -> {
                // This runs when data arrives (callback)
                System.out.println("\n[CALLBACK] Received user data!");
                return extractName(user);
            })
            .thenAccept(name -> {
                // Another callback
                System.out.println("[CALLBACK] User name: " + name);
                System.out.println("[CALLBACK] Processing complete!\n");
            });
        
        // Main thread continues immediately!
        System.out.println("Main thread is NOT blocked!");
        System.out.println("Doing other work...");
        
        for (int i = 1; i <= 5; i++) {
            System.out.println("Main thread working: " + i);
            Thread.sleep(200);
        }
        
        System.out.println("\nMain thread finished its work.");
        
        // Give callbacks time to complete
        Thread.sleep(2000);
    }
    
    private static String extractName(String json) {
        int start = json.indexOf("\"name\":\"") + 8;
        int end = json.indexOf("\"", start);
        return json.substring(start, end);
    }
}
