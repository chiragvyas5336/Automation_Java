// Write a Java program that finds the first non-repeating character in a given string using a LinkedHashMap to store character frequencies while preserving insertion order.

import java.util.LinkedHashMap;
import java.util.Map;

public class FindtheFirstNonRepeatingCharacterUsingLinkedHashMap {
    public static void main(String[] args) {
        String text = "swiss";
        LinkedHashMap<Character, Integer> frequencyMap = new LinkedHashMap<>();

        for (char ch : text.toCharArray()) {
            frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
        }

        Character firstNonRepeating = null;
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() == 1) {
                firstNonRepeating = entry.getKey();
                break;
            }
        }

        if (firstNonRepeating != null) {
            System.out.println("First non-repeating character in \"" + text + "\": " + firstNonRepeating);
        } else {
            System.out.println("No non-repeating character found in \"" + text + "\".");
        }
    }
}
