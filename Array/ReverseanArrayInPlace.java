// Write a Java program that declares an integer array, assigns numeric values to it, and reverses the array in-place by swapping elements from both ends using a for loop without using any extra array. Print the reversed array to the console.

import java.util.Arrays;

public class ReverseanArrayInPlace {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        for (int i = 0; i < numbers.length / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }

        System.out.println("Reversed array: " + Arrays.toString(numbers));
    }
}
