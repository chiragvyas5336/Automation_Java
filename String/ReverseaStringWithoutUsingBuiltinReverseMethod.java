// Write a Java program that declares a String variable, assigns a value to it, and reverses it without using any built-in reverse method. Print the reversed string to the console.

public class ReverseaStringWithoutUsingBuiltinReverseMethod {
    public static void main(String[] args) {
        String original = "Automation";
        char[] reversedChars = new char[original.length()];

        for (int i = 0; i < original.length(); i++) {
            reversedChars[i] = original.charAt(original.length() - 1 - i);
        }

        String reversed = new String(reversedChars);
        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reversed);
    }
}
