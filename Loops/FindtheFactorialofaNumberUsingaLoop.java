// Write a Java program that declares an integer variable, assigns a numeric value to it, and calculates its factorial using a for loop. Print the result to the console.

public class FindtheFactorialofaNumberUsingaLoop {
    public static void main(String[] args) {
        int number = 5;

        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
            return;
        }

        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + number + ": " + factorial);
    }
}
