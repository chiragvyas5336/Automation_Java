// Write a Java program that declares two String variables, assigns values to them, and checks whether the two strings are anagrams of each other by sorting their characters and comparing. Print the result to the console.

import java.util.Arrays;

public class CheckWhetherTwoStringsareAnagrams {
    public static void main(String[] args) {
        String first = "listen";
        String second = "silent";

        char[] firstChars = first.replaceAll("\\s+", "").toLowerCase().toCharArray();
        char[] secondChars = second.replaceAll("\\s+", "").toLowerCase().toCharArray();

        Arrays.sort(firstChars);
        Arrays.sort(secondChars);

        boolean areAnagrams = Arrays.equals(firstChars, secondChars);
        if (areAnagrams) {
            System.out.println("\"" + first + "\" and \"" + second + "\" are anagrams.");
        } else {
            System.out.println("\"" + first + "\" and \"" + second + "\" are not anagrams.");
        }
    }
}
