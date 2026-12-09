// Write a Java program that declares an integer variable, assigns a numeric value to it, and checks whether the number is divisible by both 3 and 5 using if-else statements. Print the result to the console.

public class CheckifaNumberisDivisiblebyBoth3and5 {
    public static void main(String[] args) {
        int number = 30;

        if (number % 3 == 0 && number % 5 == 0) {
            System.out.println(number + " is divisible by both 3 and 5.");
        } else {
            System.out.println(number + " is not divisible by both 3 and 5.");
        }
    }
}
