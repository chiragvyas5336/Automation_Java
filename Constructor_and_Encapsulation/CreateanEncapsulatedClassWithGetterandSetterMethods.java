// Write a Java program that creates a class named Person with a private variable age, and provides public getter and setter methods to access and update the private variable. Create an object and use the setter and getter to set and print the age.

public class CreateanEncapsulatedClassWithGetterandSetterMethods {
    static class Person {
        private int age;

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }
    }

    public static void main(String[] args) {
        Person person = new Person();
        person.setAge(25);
        System.out.println("Person age: " + person.getAge());
    }
}
