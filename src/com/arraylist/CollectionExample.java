package com.arraylist;
import java.util.*;  // Import Collection classes

public class CollectionExample {
    public static void main(String[] args) {
        // Create a Collection (ArrayList)
        List<String> fruits = new ArrayList<>();

        // Add elements to the collection
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");

        System.out.println("Fruits Collection: " + fruits);

        // Remove an element
        fruits.remove("Banana");
        System.out.println("After removing Banana: " + fruits);

        // Check if collection contains a particular element
        if(fruits.contains("Mango")) {
            System.out.println("Mango is in the collection.");
        }

        // Iterate using for-each loop
        System.out.println("Iterating the collection:");
        for(String fruit : fruits) {
            System.out.println(fruit);
        }

        // Size of the collection
        System.out.println("Total fruits: " + fruits.size());

        // Clear the collection
        fruits.clear();
        System.out.println("After clearing: " + fruits);
    }
}
