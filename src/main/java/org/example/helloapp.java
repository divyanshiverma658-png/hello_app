package org.example;

public class helloapp {

    public static void main(String[] args) {

        StringBuilder names = new StringBuilder();

        // Check if no arguments are provided
        if (args.length == 0) {
            names.append("World");
        } else {
            // Use enhanced for loop to iterate through names
            for (String name : args) {
                if (names.length() > 0) {
                    names.append(", ");
                }
                names.append(name);
            }
        }

        // Print greeting
        System.out.println("Hello, " + names.toString() + "!");
    }
}