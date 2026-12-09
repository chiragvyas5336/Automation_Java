// Write a Java program that declares a String variable containing a sentence, splits it into words, and finds the longest word by comparing the length of each word using a for-each loop. Print the longest word to the console.

public class FindtheLongestWordinaSentence {
    public static void main(String[] args) {
        String sentence = "Java collections and string manipulation are powerful";
        String[] words = sentence.trim().split("\\s+");
        String longestWord = "";

        for (String word : words) {
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        System.out.println("Sentence: \"" + sentence + "\"");
        System.out.println("Longest word: " + longestWord);
    }
}
