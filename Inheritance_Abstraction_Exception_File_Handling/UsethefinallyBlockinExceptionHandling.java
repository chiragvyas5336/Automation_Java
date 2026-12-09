// Write a Java program that uses try-catch-finally blocks to demonstrate that the finally block always executes regardless of whether an exception occurs or not. Print messages from each block to show the execution order.

public class UsethefinallyBlockinExceptionHandling {
    public static void main(String[] args) {
        System.out.println("--- Case 1: No Exception ---");
        demonstrate(2);

        System.out.println("\n--- Case 2: Exception Occurs ---");
        demonstrate(0);
    }

    static void demonstrate(int denominator) {
        try {
            System.out.println("Entering try block.");
            int result = 10 / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Catch block executed: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed.");
        }
    }
}
