// Write a Java program that creates a HashMap to store student IDs as keys and student names as values, and prints all key-value pairs using a for-each loop with Map.Entry.

import java.util.HashMap;
import java.util.Map;

public class StoreandPrintKeyValuePairsUsingHashMap {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "Alice");
        students.put(102, "Bob");
        students.put(103, "Charlie");
        students.put(104, "Diana");
        students.put(105, "Ethan");

        System.out.println("Student ID -> Name:");
        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
