// Write a Java program that uses a for loop to print the Fibonacci series up to N terms where each number is the sum of the two numbers before it.

public class PrintFibonacciSeriesuptoNTerms {
    public static void main(String[] args) {
        int n = 10;
        int first = 0;
        int second = 1;

        System.out.println("Fibonacci series up to " + n + " terms:");
        for (int i = 1; i <= n; i++) {
            System.out.print(first + (i < n ? " " : ""));
            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }
}
