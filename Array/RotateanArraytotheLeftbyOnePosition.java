// Write a Java program that declares an integer array and rotates it to the left by one position by shifting all elements one index to the left and placing the first element at the end. Print the rotated array to the console.

import java.util.Arrays;

public class RotateanArraytotheLeftbyOnePosition {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        if (numbers.length > 1) {
            int first = numbers[0];
            for (int i = 0; i < numbers.length - 1; i++) {
                numbers[i] = numbers[i + 1];
            }
            numbers[numbers.length - 1] = first;
        }

        System.out.println("Rotated array: " + Arrays.toString(numbers));
    }
}
