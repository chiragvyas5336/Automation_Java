// Write a Java program that creates a class Student with an id field, a regular constructor to initialize the id, and a copy constructor that creates a new object by copying the values from an existing object. Print both objects to verify the copy.

public class CreateaCopyConstructorinJava {
    static class Student {
        int id;

        Student(int id) {
            this.id = id;
        }

        Student(Student other) {
            this.id = other.id;
        }

        @Override
        public String toString() {
            return "Student{id=" + id + "}";
        }
    }

    public static void main(String[] args) {
        Student original = new Student(101);
        Student copy = new Student(original);

        System.out.println("Original: " + original);
        System.out.println("Copy: " + copy);
    }
}
