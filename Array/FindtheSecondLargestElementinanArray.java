// Write a Java program that declares an integer array, assigns numeric values to it, and finds the second largest element in the array using a single for loop. Print the result to the console.

public class FindtheSecondLargestElementinanArray {
    public static void main(String[] args) {
        int[] numbers = {12, 35, 1, 10, 34, 1};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : numbers) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        if (secondLargest != Integer.MIN_VALUE) {
            System.out.println("Second largest element: " + secondLargest);
        } else {
            System.out.println("No second largest element found.");
        }
    }
}
