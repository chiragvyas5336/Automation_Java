// Write a Java program that attempts to divide a number by zero inside a try block and handles the ArithmeticException using a catch block to prevent the program from crashing. Print an appropriate error message.

public class HandleDividebyZeroExceptionUsingtrycatch {
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0;

        try {
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero (" + e.getMessage() + ").");
        }

        System.out.println("Program continues after exception handling.");
    }
}
