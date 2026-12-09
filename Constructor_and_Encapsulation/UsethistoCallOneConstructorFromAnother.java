// Write a Java program that demonstrates the use of this() to call one constructor from another constructor within the same class. Print messages from both constructors to show the order of execution.

public class UsethistoCallOneConstructorFromAnother {
    static class Demo {
        Demo() {
            this("Called from default constructor");
            System.out.println("Default constructor executed.");
        }

        Demo(String message) {
            System.out.println("Parameterized constructor executed: " + message);
        }
    }

    public static void main(String[] args) {
        new Demo();
    }
}
