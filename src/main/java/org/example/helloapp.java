package org.example;

public class helloapp {
    public static void main(String[] args) {

        String names;

        // Check if no arguments are provided
        if (args.length == 0) {
            names = "World";
        } else {
            // Use String.join() to concatenate names
            names = String.join(", ", args);
        }

        // Print greeting
        System.out.println("Hello, " + names + "!");
    }
}