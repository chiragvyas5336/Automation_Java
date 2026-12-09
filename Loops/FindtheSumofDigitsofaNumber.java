// Write a Java program that declares an integer variable, assigns a numeric value to it, and calculates the sum of all its digits using a while loop. Print the result to the console.

public class FindtheSumofDigitsofaNumber {
    public static void main(String[] args) {
        int number = 4567;
        int temp = Math.abs(number);
        int sum = 0;

        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        System.out.println("Sum of digits of " + number + ": " + sum);
    }
}
