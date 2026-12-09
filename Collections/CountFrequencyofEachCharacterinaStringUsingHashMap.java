// Write a Java program that takes a string and counts the frequency of each character using a HashMap. Print each character and its count to the console.

import java.util.HashMap;
import java.util.Map;

public class CountFrequencyofEachCharacterinaStringUsingHashMap {
    public static void main(String[] args) {
        String text = "programming";
        HashMap<Character, Integer> frequencyMap = new HashMap<>();

        for (char ch : text.toCharArray()) {
            frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
        }

        System.out.println("Character frequencies in \"" + text + "\":");
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
