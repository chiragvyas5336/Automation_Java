// Write a Java program that creates a class named Employee with id and name fields, initializes them using a parameterized constructor, and prints the values using a display method.

public class UseaParameterizedConstructortoInitializeValues {
    static class Employee {
        int id;
        String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        void display() {
            System.out.println("Employee ID: " + id + ", Name: " + name);
        }
    }

    public static void main(String[] args) {
        Employee employee = new Employee(101, "Alice");
        employee.display();
    }
}
