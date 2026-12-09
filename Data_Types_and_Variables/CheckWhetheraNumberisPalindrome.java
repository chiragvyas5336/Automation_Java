// Write a Java program that declares a variable, assigns a numeric value to it, and checks whether the number is a palindrome or not using a while loop. Print the result to the console.

public class CheckWhetheraNumberisPalindrome {
    public static void main(String[] args) {
        int number = 121;
        int temp = number;
        int reversed = 0;

        while (temp > 0) {
            reversed = reversed * 10 + (temp % 10);
            temp /= 10;
        }

        if (number >= 0 && number == reversed) {
            System.out.println(number + " is a palindrome.");
        } else {
            System.out.println(number + " is not a palindrome.");
        }
    }
}
