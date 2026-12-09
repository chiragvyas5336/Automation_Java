// Write a Java program to implement an abstract class Vehicle with an abstract method start() and a non-abstract method fuelType(), extend it in Car, and call both methods using a Vehicle reference.

public class ImplementanAbstractClassinJava {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
        v.fuelType();
    }
}

abstract class Vehicle {
    abstract void start();

    void fuelType() {
        System.out.println("Runs on fuel");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with key");
    }
}
