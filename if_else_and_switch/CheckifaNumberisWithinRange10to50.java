// Write a Java program that declares an integer variable, assigns a numeric value to it, and checks whether the number falls within the range of 10 to 50 inclusive using if-else statements. Print the result to the console.

public class CheckifaNumberisWithinRange10to50 {
    public static void main(String[] args) {
        int number = 32;

        if (number >= 10 && number <= 50) {
            System.out.println(number + " is within the range 10 to 50.");
        } else {
            System.out.println(number + " is outside the range 10 to 50.");
        }
    }
}
