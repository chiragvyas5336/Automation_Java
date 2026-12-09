// Write a Java program that creates a class named Student with a default constructor that prints a message when an object is created. Create an object of the class in the main method.

public class CreateaClassWithaDefaultConstructor {
    static class Student {
        Student() {
            System.out.println("Student object created using default constructor.");
        }
    }

    public static void main(String[] args) {
        Student student = new Student();
    }
}
