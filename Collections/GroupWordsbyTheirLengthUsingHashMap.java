// Write a Java program that takes an array of words and groups them by their length using a HashMap where the key is the word length and the value is a list of words with that length. Print all groups to the console.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupWordsbyTheirLengthUsingHashMap {
    public static void main(String[] args) {
        String[] words = {"cat", "dog", "apple", "bat", "grape", "pear", "kiwi", "plum"};
        HashMap<Integer, List<String>> groupedWords = new HashMap<>();

        for (String word : words) {
            groupedWords.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        }

        System.out.println("Words grouped by length:");
        for (Map.Entry<Integer, List<String>> entry : groupedWords.entrySet()) {
            System.out.println("Length " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
