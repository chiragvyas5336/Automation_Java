// Write a Java program that creates a parent class Animal with a method makeSound(), and a child class Dog that extends Animal and overrides the makeSound() method. Create a Dog object using a parent class reference and call the method.

public class OverrideaMethodUsingInheritance {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.makeSound();
    }
}

class Animal {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog barks: Woof!");
    }
}
