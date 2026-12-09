// Write a Java program that demonstrates the difference between pre-increment (++a) and post-increment (a++) operators by printing the values before and after each operation.

public class DemonstratePreIncrementandPostIncrementOperators {
    public static void main(String[] args) {
        int a = 5;
        System.out.println("Before post-increment, a = " + a);
        System.out.println("During post-increment (a++): " + (a++));
        System.out.println("After post-increment, a = " + a);

        a = 5;
        System.out.println("\nBefore pre-increment, a = " + a);
        System.out.println("During pre-increment (++a): " + (++a));
        System.out.println("After pre-increment, a = " + a);
    }
}
