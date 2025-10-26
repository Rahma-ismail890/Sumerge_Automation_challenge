package org.example;

// Import required classes (no need for IO import for println)
public class Main {
    public static void main(String[] args) {
        // Use System.out.println instead of println
        System.out.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            // Use System.out.println for loop output
            System.out.println("i = " + i);
        }
    }
}
