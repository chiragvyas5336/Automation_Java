// Write a Java program that creates a parent class A and a child class B that extends A, and demonstrates constructor chaining in inheritance by showing the order in which constructors are called when a child class object is created.

public class DemonstrateConstructorChaininginInheritance {
    static class A {
        A() {
            System.out.println("Constructor of Parent class A called.");
        }
    }

    static class B extends A {
        B() {
            super();
            System.out.println("Constructor of Child class B called.");
        }
    }

    public static void main(String[] args) {
        new B();
    }
}
