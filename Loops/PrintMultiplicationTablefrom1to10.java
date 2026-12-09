// Write a Java program that uses nested for loops to print the complete multiplication table from 1 to 10 in a grid format.

public class PrintMultiplicationTablefrom1to10 {
    public static void main(String[] args) {
        System.out.println("Multiplication Table (1 to 10):");
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
}
