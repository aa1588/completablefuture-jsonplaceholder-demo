package com.demo.blocking;

// Future.get() - Blocking Behavior
import java.util.concurrent.*;

public class FutureBlockingExample {
    public static void main(String[] args) {
        try (ExecutorService executor = Executors.newSingleThreadExecutor()) {

            // Submit task to background thread
            Future<String> future = executor.submit(() -> {
                System.out.println("Background: Starting long task...");
                Thread.sleep(3000); // Simulates 3-second operation
                return "Task completed!";
            });

            System.out.println("Main: Task submitted");
            System.out.println("Main: Calling future.get()...");

            try {
                // THIS BLOCKS THE MAIN THREAD!
                // Main thread waits here until result is ready
                String result = future.get(); // ⏸ BLOCKING CALL

                System.out.println("Main: Received result: " + result);
                System.out.println("Main: Can now continue...");

            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }

            executor.shutdown();
        }
    }
}

// Better approach with CompletableFuture (non-blocking)
class CompletableFutureExample {
    public static void main(String[] args) {
        CompletableFuture<String> future = 
            CompletableFuture.supplyAsync(() -> {
                try {
                    Thread.sleep(3000);
                    return "Task completed!";
                } catch (InterruptedException e) {
                    return "Error";
                }
            });
        
        // Use callback instead of blocking
        future.thenAccept(result -> {
            System.out.println("Result: " + result);
        });
        
        // Main thread continues immediately
        System.out.println("Main thread not blocked!");
    }
}