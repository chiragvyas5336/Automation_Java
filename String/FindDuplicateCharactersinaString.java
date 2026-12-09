// Write a Java program that declares a String variable, assigns a value to it, and finds all duplicate characters in the string using nested for loops. Print all duplicate characters to the console.

public class FindDuplicateCharactersinaString {
    public static void main(String[] args) {
        String text = "programming";
        char[] chars = text.toCharArray();

        System.out.println("Duplicate characters in \"" + text + "\":");
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '\0' || chars[i] == ' ') {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    count++;
                    chars[j] = '\0';
                }
            }
            if (count > 1) {
                System.out.println(chars[i]);
            }
        }
    }
}
