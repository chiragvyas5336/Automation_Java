// Write a Java program that declares two integer variables, assigns numeric values to them, and performs all arithmetic operations including addition, subtraction, multiplication, division, and modulus. Print all results to the console.

public class PerformAllArithmeticOperationsonTwoNumbers {
    public static void main(String[] args) {
        int a = 20;
        int b = 6;

        System.out.println("Numbers: a = " + a + ", b = " + b);
        System.out.println("Addition (a + b): " + (a + b));
        System.out.println("Subtraction (a - b): " + (a - b));
        System.out.println("Multiplication (a * b): " + (a * b));
        if (b != 0) {
            System.out.println("Division (a / b): " + (a / b));
            System.out.println("Modulus (a % b): " + (a % b));
        } else {
            System.out.println("Division and Modulus by zero are not allowed.");
        }
    }
}
