// Write a Java program that declares a String variable, assigns a value to it, and finds the first character that does not repeat in the string using nested for loops. Print the result to the console.

public class FindtheFirstNonRepeatingCharacterinaString {
    public static void main(String[] args) {
        String text = "swiss";
        Character firstNonRepeating = null;

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);
            boolean isRepeated = false;

            for (int j = 0; j < text.length(); j++) {
                if (i != j && current == text.charAt(j)) {
                    isRepeated = true;
                    break;
                }
            }

            if (!isRepeated) {
                firstNonRepeating = current;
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
