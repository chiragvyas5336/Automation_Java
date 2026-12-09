// Write a Java program that declares an integer array containing numbers from 1 to N with one number missing, and finds the missing number using the sum formula. Print the missing number to the console.

public class FindtheMissingNumberinanArrayfrom1toN {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 4, 5, 6};
        int n = numbers.length + 1;

        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;

        for (int num : numbers) {
            actualSum += num;
        }

        long missingNumber = expectedSum - actualSum;
        System.out.println("Missing number: " + missingNumber);
    }
}
