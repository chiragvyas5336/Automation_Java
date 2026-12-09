// Write a Java program that creates an ArrayList of integers with unsorted values and sorts it in ascending order using Collections.sort(). Print the list before and after sorting.

import java.util.ArrayList;
import java.util.Collections;

public class SortanArrayListinAscendingOrder {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(42);
        numbers.add(15);
        numbers.add(89);
        numbers.add(7);
        numbers.add(23);
        numbers.add(56);

        System.out.println("Before sorting: " + numbers);

        Collections.sort(numbers);

        System.out.println("After sorting: " + numbers);
    }
}
