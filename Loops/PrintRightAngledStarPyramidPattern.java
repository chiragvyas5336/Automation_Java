// Write a Java program that uses nested for loops to print a right angled star pyramid pattern of 5 rows.

public class PrintRightAngledStarPyramidPattern {
    public static void main(String[] args) {
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
