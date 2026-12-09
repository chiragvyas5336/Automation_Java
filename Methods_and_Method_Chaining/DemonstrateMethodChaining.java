// Write a Java program that demonstrates method chaining by returning the current object (this) from methods and calling multiple methods in a single chain.

public class DemonstrateMethodChaining {
    static class Student {
        private String name;
        private int age;

        public Student setName(String name) {
            this.name = name;
            return this;
        }

        public Student setAge(int age) {
            this.age = age;
            return this;
        }

        public void display() {
            System.out.println("Student Name: " + name + ", Age: " + age);
        }
    }

    public static void main(String[] args) {
        new Student()
                .setName("Alice")
                .setAge(21)
                .display();
    }
}
