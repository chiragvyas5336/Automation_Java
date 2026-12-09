// Write a Java program that creates a parent class Person with a variable name and a child class Student with a variable of the same name. Use the super keyword inside a method to access and print both the child and parent class variable values.

public class UsethesuperKeywordtoAccessParentClassVariable {
    public static void main(String[] args) {
        Student student = new Student();
        student.displayNames();
    }
}

class Person {
    String name = "Parent Person";
}

class Student extends Person {
    String name = "Child Student";

    void displayNames() {
        System.out.println("Child class name: " + name);
        System.out.println("Parent class name: " + super.name);
    }
}
