// Write a Java program that declares an integer variable, assigns a numeric value to it, and checks whether the number is a palindrome or not using a while loop. Print the result to the console.

public class CheckWhetheraNumberisaPalindrome {
    public static void main(String[] args) {
        int number = 12321;
        int temp = number;
        int reversed = 0;

        while (temp > 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp /= 10;
        }

        if (number >= 0 && number == reversed) {
            System.out.println(number + " is a palindrome number.");
        } else {
            System.out.println(number + " is not a palindrome number.");
        }
    }
}
