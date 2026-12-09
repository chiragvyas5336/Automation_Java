// Write a Java program that defines a method to add two numbers and return the result, then calls the method from main and prints the sum.

public class WriteaMethodtoAddTwoNumbersandReturntheResult {
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int result = add(15, 25);
        System.out.println("Sum of 15 and 25: " + result);
    }
}
