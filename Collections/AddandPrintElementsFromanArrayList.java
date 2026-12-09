// Write a Java program that creates an ArrayList of integers, adds at least 5 numbers to it, and prints all elements using a for-each loop.

import java.util.ArrayList;

public class AddandPrintElementsFromanArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("Elements in the ArrayList:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }
}

