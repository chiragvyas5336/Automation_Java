// Write a Java program that declares a String variable, assigns a value to it, and compresses it by replacing consecutive repeated characters with the character followed by its count. For example "aabbb" becomes "a2b3". Print the compressed string to the console.

public class CompressaStringUsingCharacterCount {
    public static void main(String[] args) {
        String text = "aabbb";
        StringBuilder compressed = new StringBuilder();

        int i = 0;
        while (i < text.length()) {
            char current = text.charAt(i);
            int count = 1;
            while (i + count < text.length() && text.charAt(i + count) == current) {
                count++;
            }
            compressed.append(current).append(count);
            i += count;
        }

        System.out.println("Original String: " + text);
        System.out.println("Compressed String: " + compressed);
    }
}
