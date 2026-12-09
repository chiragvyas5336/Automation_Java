// Write a Java program that declares two integer variables, assigns numeric values to them, and finds the maximum of the two numbers using the ternary operator. Print the result to the console.

public class FindMaximumofTwoNumbersUsingTernaryOperator {
    public static void main(String[] args) {
        int a = 25;
        int b = 40;

        int max = (a > b) ? a : b;

        System.out.println("Maximum of " + a + " and " + b + " is: " + max);
    }
}
