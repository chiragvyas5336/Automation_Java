// Write a Java program that declares a char variable, assigns a character value to it, and checks whether the character is a digit, an alphabet, or a special character using if-else statements. Print the result to the console.

public class CheckCharacterTypeDigitAlphabetorSpecialCharacter {
    public static void main(String[] args) {
        char ch = 'A';

        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            System.out.println("'" + ch + "' is an Alphabet.");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("'" + ch + "' is a Digit.");
        } else {
            System.out.println("'" + ch + "' is a Special Character.");
        }
    }
}
