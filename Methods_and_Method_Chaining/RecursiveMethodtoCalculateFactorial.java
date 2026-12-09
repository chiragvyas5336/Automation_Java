// Write a Java program that creates a recursive method named factorial which calls itself to calculate the factorial of a given number. Print the result to the console.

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
