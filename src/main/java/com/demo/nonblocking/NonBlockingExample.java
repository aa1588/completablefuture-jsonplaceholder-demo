package com.demo.nonblocking;// Non-Blocking I/O Example with CompletableFuture
import java.util.concurrent.CompletableFuture;

public class NonBlockingExample {
    public static void main(String[] args) {

        System.out.println("Starting async tasks...");
        
        // Start both tasks immediately (non-blocking)
        CompletableFuture<String> futureA = 
            CompletableFuture.supplyAsync(() -> fetchFile("fileA.txt"));
        
        CompletableFuture<String> futureB = 
            CompletableFuture.supplyAsync(() -> fetchFile("fileB.txt"));
        
        // Main thread can continue doing other work
        System.out.println("Main thread doing other work...");
        doOtherWork();
        
        // Combine results when both complete
        CompletableFuture<String> combined = futureA
            .thenCombine(futureB, (a, b) -> {
                return processFiles(a, b);
            });
        
        // Get final result (this will wait if not ready)
        combined.thenAccept(result -> 
            System.out.println("Result: " + result)
        );


        // Total time: ~2 seconds (tasks run in parallel)
    }
    
    private static String fetchFile(String filename) {
        try {
            Thread.sleep(2000);
            return "Content of " + filename;
        } catch (InterruptedException e) {
            return "Error";
        }
    }
    
    private static void doOtherWork() {
        System.out.println("Doing important work...");
        // Main thread is not blocked!
    }
    
    private static String processFiles(String a, String b) {
        return a + " + " + b;
    }
}