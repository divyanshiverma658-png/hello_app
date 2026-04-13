package org.example;

public class helloapp {

    public static void main(String[] args) {

        String name;

        // Check if argument is provided
        if (args.length > 0) {
            name = args[0];
        } else {
            name = "World"; // Default value
        }

        // Print greeting
        System.out.println("Hello, " + name + "!");
    }
}