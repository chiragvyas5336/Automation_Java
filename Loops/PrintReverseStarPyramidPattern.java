// Write a Java program that uses nested for loops to print a reverse star pyramid pattern where the number of stars decreases from top to bottom.

public class PrintReverseStarPyramidPattern {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
