package com.demo.blocking;

// Blocking I/O Example - Sequential Execution
public class BlockingExample {

    public static void main(String[] args) {
        System.out.println("Starting tasks...");

        long startTime = System.currentTimeMillis();

        // Task 1 - BLOCKS main thread for 2 seconds
        String fileA = fetchFileBlocking("fileA.txt");
        System.out.println("File A: " + fileA);

        // Task 2 - BLOCKS main thread for 2 more seconds
        String fileB = fetchFileBlocking("fileB.txt");
        System.out.println("File B: " + fileB);

        // Process results - BLOCKS for 1 second
        String result = processFiles(fileA, fileB);
        System.out.println("Result: " + result);

        long endTime = System.currentTimeMillis();
        System.out.println("Total time taken: " + (endTime-startTime));
        // Total time: 5 seconds
    }

    private static String fetchFileBlocking(String filename) {
        try {
            // Simulates blocking I/O operation
            Thread.sleep(2000);
            return "Content of " + filename;
        } catch (InterruptedException e) {
            return "Error";
        }
    }

    private static String processFiles(String a, String b) {
        try {
            Thread.sleep(1000);
            return a + " + " + b;
        } catch (InterruptedException e) {
            return "Error";
        }
    }
}
