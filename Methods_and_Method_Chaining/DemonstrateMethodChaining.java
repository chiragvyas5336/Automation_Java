// Write a Java program that demonstrates method chaining by creating a class where each method returns the same object using the this keyword, allowing multiple methods to be called in a single line.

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
        new Student().setName("Alice").setAge(21).display();
    }
}
