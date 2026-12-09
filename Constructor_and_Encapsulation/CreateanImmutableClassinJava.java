// Write a Java program that creates an immutable class named Employee where the value of the id field cannot be changed after the object is created. Use final class and final field with only a getter method and no setter.

public class CreateanImmutableClassinJava {
    static final class Employee {
        private final int id;

        public Employee(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }
    }

    public static void main(String[] args) {
        Employee employee = new Employee(1001);
        System.out.println("Immutable Employee ID: " + employee.getId());
        // employee.id = 1002; // Compile-time error: id is final and has no setter
    }
}
