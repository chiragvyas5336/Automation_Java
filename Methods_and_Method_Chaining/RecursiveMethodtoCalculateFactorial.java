// Write a Java program that calculates the factorial of a given number using a recursive method and prints the result to the console.

public class RecursiveMethodtoCalculateFactorial {
    static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number must be non-negative.");
        }
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int number = 5;
        System.out.println("Factorial of " + number + ": " + factorial(number));
    }
}
