// Write a Java program that declares a String variable, assigns a value to it, and checks whether the string is a palindrome or not by reversing it and comparing with the original. Print the result to the console.

public class CheckWhetheraStringisaPalindrome {
    public static void main(String[] args) {
        String original = "madam";
        StringBuilder reversedBuilder = new StringBuilder();

        for (int i = original.length() - 1; i >= 0; i--) {
            reversedBuilder.append(original.charAt(i));
        }

        String reversed = reversedBuilder.toString();
        if (original.equalsIgnoreCase(reversed)) {
            System.out.println("\"" + original + "\" is a palindrome.");
        } else {
            System.out.println("\"" + original + "\" is not a palindrome.");
        }
    }
}
