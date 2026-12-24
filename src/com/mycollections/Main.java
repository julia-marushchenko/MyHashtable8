/**
 *  Java program to store objects of String type with keys.
 */

package com.mycollections;

import java.util.Hashtable;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Hashtable<Integer, String> myTable = new Hashtable<>();

        // Add.
        myTable.put(1, "String");
        myTable.put(2, "String");
        myTable.put(3, "String");
        myTable.put(4, "String");
        myTable.put(5, "String");
        myTable.put(6, "String");
        myTable.put(7, "String");
        myTable.put(8, "String");
        myTable.put(9, "String");

        // Read.
        System.out.println(myTable); // Output: {9=String, 8=String, 7=String, 6=String, 5=String, 4=String, 3=String,
                                     // 2=String, 1=String}

        // Update.
        myTable.remove(9);

        // Read.
        System.out.println(myTable); // Output: {8=String, 7=String, 6=String, 5=String, 4=String, 3=String, 2=String,
                                     // 1=String}

        // Clear.
        myTable.clear();

    }
}