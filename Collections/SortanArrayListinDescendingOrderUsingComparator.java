// Write a Java program that creates an ArrayList of integers and sorts it in descending order using Collections.sort() with Collections.reverseOrder() as the Comparator. Print the list before and after sorting.

import java.util.ArrayList;
import java.util.Collections;

public class SortanArrayListinDescendingOrderUsingComparator {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(42);
        numbers.add(15);
        numbers.add(89);
        numbers.add(7);
        numbers.add(23);
        numbers.add(56);

        System.out.println("Before sorting: " + numbers);

        Collections.sort(numbers, Collections.reverseOrder());

        System.out.println("After sorting (descending): " + numbers);
    }
}
