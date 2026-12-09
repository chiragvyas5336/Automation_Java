// Write a Java program that uses a method with varargs (variable-length arguments) to sum any number of integer arguments and prints the results.

public class UseVarargstoSumNumbers {
    static int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Sum of (10, 20): " + sum(10, 20));
        System.out.println("Sum of (1, 2, 3, 4, 5): " + sum(1, 2, 3, 4, 5));
    }
}
