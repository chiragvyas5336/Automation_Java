// Write a Java program that declares a final variable, assigns a value to it, and demonstrates that a final variable cannot be reassigned. Show what happens when reassignment is attempted.

public class DemonstratefinalVariableBehaviorinJava {
    public static void main(String[] args) {
        final int maxLimit = 100;
        System.out.println("Initial final variable value: " + maxLimit);

        // Attempting to reassign a final variable causes a compile-time error:
        // maxLimit = 200; // error: cannot assign a value to final variable maxLimit

        System.out.println("A final variable cannot be reassigned; attempting 'maxLimit = 200;' causes a compile-time error.");
    }
}
