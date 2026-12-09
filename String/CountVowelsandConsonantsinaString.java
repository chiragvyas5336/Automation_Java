// Write a Java program that declares a String variable, assigns a value to it, and counts the total number of vowels and consonants in the string using a for-each loop. Print both counts to the console.

public class CountVowelsandConsonantsinaString {
    public static void main(String[] args) {
        String text = "Hello World";
        int vowels = 0;
        int consonants = 0;

        for (char ch : text.toLowerCase().toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("String: \"" + text + "\"");
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}
