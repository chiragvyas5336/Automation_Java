// Write a Java program that declares an integer array containing zeros and non-zero values, and moves all zeros to the end of the array while maintaining the order of non-zero elements. Print the updated array to the console.

import java.util.Arrays;

public class MoveAllZerostotheEndofanArray {
    public static void main(String[] args) {
        int[] numbers = {0, 1, 0, 3, 12, 0, 5};
        int insertPos = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] != 0) {
                numbers[insertPos++] = numbers[i];
            }
        }

        while (insertPos < numbers.length) {
            numbers[insertPos++] = 0;
        }

        System.out.println("Updated array: " + Arrays.toString(numbers));
    }
}
