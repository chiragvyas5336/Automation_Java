// Write a Java program that declares an integer array and checks whether it is sorted in ascending order by comparing adjacent elements using a for loop. Print the result to the console.

import java.util.Arrays;

public class CheckWhetheranArrayisSortedinAscendingOrder {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 20, 25};
        boolean isSorted = true;

        for (int i = 0; i < numbers.length - 1; i++) {
            if (numbers[i] > numbers[i + 1]) {
                isSorted = false;
                break;
            }
        }

        if (isSorted) {
            System.out.println(Arrays.toString(numbers) + " is sorted in ascending order.");
        } else {
            System.out.println(Arrays.toString(numbers) + " is not sorted in ascending order.");
        }
    }
}
