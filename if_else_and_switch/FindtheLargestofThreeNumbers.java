// Write a Java program that declares three integer variables, assigns numeric values to them, and finds the largest of the three numbers using if-else if-else statements. Print the result to the console.

public class FindtheLargestofThreeNumbers {
    public static void main(String[] args) {
        int a = 25;
        int b = 42;
        int c = 18;
        int largest;

        if (a >= b && a >= c) {
            largest = a;
        } else if (b >= a && b >= c) {
            largest = b;
        } else {
            largest = c;
        }

        System.out.println("Largest number among " + a + ", " + b + ", and " + c + " is: " + largest);
    }
}
