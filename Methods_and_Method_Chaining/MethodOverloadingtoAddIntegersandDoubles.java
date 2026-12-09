// Write a Java program that demonstrates method overloading by defining add() methods to add integers and doubles. Call both overloaded methods from main and print the results.

public class MethodOverloadingtoAddIntegersandDoubles {
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("Sum of integers (10 + 20): " + add(10, 20));
        System.out.println("Sum of doubles (12.5 + 7.25): " + add(12.5, 7.25));
    }
}
