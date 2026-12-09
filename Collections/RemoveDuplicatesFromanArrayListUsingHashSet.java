// Write a Java program that creates an ArrayList with duplicate values, removes all duplicates by converting it to a HashSet, and prints only the unique elements.

import java.util.ArrayList;
import java.util.HashSet;

public class RemoveDuplicatesFromanArrayListUsingHashSet {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);
        numbers.add(50);
        numbers.add(30);

        HashSet<Integer> uniqueNumbers = new HashSet<>(numbers);

        System.out.println("Unique elements:");
        for (int number : uniqueNumbers) {
            System.out.println(number);
        }
    }
}
