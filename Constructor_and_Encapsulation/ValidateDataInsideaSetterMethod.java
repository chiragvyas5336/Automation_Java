// Write a Java program that creates a class Person with a private variable age and validates the age inside the setter method to allow only positive values. Print the age if valid or an error message if invalid.

public class ValidateDataInsideaSetterMethod {
    static class Person {
        private int age;

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            if (age > 0) {
                this.age = age;
                System.out.println("Valid age: " + this.age);
            } else {
                System.out.println("Error: Age must be positive. Received: " + age);
            }
        }
    }

    public static void main(String[] args) {
        Person person = new Person();
        person.setAge(22);
        person.setAge(-5);
    }
}
