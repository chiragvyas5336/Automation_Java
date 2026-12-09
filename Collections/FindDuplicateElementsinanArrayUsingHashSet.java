// Write a Java program that declares an integer array with duplicate values and finds all duplicate elements using a HashSet. Print each duplicate element to the console.

import java.util.HashSet;

public class FindDuplicateElementsinanArrayUsingHashSet {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 20, 40, 10, 50, 20};
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : numbers) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        System.out.println("Duplicate elements:");
        for (int dup : duplicates) {
            System.out.println(dup);
        }
    }
}
