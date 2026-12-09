// Write a Java program that declares a String variable containing multiple words, splits it by spaces using the split() method, and counts the total number of words. Print the word count to the console.

public class CounttheNumberofWordsinaString {
    public static void main(String[] args) {
        String sentence = "Java makes string handling easy";
        String trimmed = sentence.trim();
        String[] words = trimmed.isEmpty() ? new String[0] : trimmed.split("\\s+");

        System.out.println("Sentence: \"" + sentence + "\"");
        System.out.println("Total number of words: " + words.length);
    }
}
