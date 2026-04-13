package org.example;

public class helloapp {

    public static void main(String[] args) {

        String names;

        // Check if arguments are provided
        if (args.length > 0) {
            // Join all names with comma and space
            names = String.join(", ", args);
        } else {
            names = "World"; // Default value
        }

        // Display greeting
        System.out.println("Hello, " + names + "!");
    }
}