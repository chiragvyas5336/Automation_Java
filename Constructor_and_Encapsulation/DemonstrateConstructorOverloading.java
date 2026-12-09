// Write a Java program that demonstrates constructor overloading by creating multiple constructors in the same class with different parameters. Create objects using each constructor and print the results.

public class DemonstrateConstructorOverloading {
    static class Book {
        String title;
        double price;

        Book() {
            this.title = "Unknown";
            this.price = 0.0;
        }

        Book(String title) {
            this.title = title;
            this.price = 0.0;
        }

        Book(String title, double price) {
            this.title = title;
            this.price = price;
        }

        void display() {
            System.out.println("Title: " + title + ", Price: " + price);
        }
    }

    public static void main(String[] args) {
        Book book1 = new Book();
        Book book2 = new Book("Java Programming");
        Book book3 = new Book("Effective Java", 45.50);

        book1.display();
        book2.display();
        book3.display();
    }
}
