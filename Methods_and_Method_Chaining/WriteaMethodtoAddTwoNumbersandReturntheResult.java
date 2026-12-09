// Write a Java program that creates a method named addNumbers which takes two integer parameters, adds them, and returns the result. Call the method from the main method and print the result to the console.

public class WriteaMethodtoAddTwoNumbersandReturntheResult {
    static int addNumbers(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int result = addNumbers(15, 25);
        System.out.println("Sum of 15 and 25: " + result);
    }
}
