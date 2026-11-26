/**
 *  Java program to store unique numbers. print them, and modify collection.
 */

package com.mycollections;

import java.util.Set;
import java.util.TreeSet;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create an instance of Set.
        Set<Float> numbers = new TreeSet<>();

        // Add numbers with float type.
        numbers.add(1.2f);
        numbers.add(7.9f);
        numbers.add(6.3f);
        numbers.add(2.5f);
        numbers.add(2.8f);
        numbers.add(6.3f);

        // Printing numbers from the collection to the console.
        System.out.println(numbers); // Output: [1.2, 2.5, 2.8, 6.3, 7.9]

        // Delete element with value 1.2.
        numbers.remove(1.2f);

        // Printing numbers from the collection to the console.
        System.out.println(numbers); // Output: [2.5, 2.8, 6.3, 7.9]

        // Clear.
        numbers.clear();

    }
}