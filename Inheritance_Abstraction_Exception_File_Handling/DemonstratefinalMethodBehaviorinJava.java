// Write a Java program that creates a class A with a final method show(), and a child class B that extends A. Demonstrate that a final method cannot be overridden in the child class.

public class DemonstratefinalMethodBehaviorinJava {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
        System.out.println("Attempting to override a final method in class B causes a compile-time error.");
    }
}

class A {
    final void show() {
        System.out.println("Final method show() in class A.");
    }
}

class B extends A {
    // Attempting to override show() causes a compile-time error:
    // @Override
    // void show() { } // error: show() in B cannot override show() in A; overridden method is final
}
