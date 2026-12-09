// Write a Java program that declares a String variable containing spaces, removes all spaces from it using the replace() method, and prints the result to the console.

public class RemoveAllSpacesFromaString {
    public static void main(String[] args) {
        String text = "Java Automation Testing";
        String withoutSpaces = text.replace(" ", "");

        System.out.println("Original String: \"" + text + "\"");
        System.out.println("Without Spaces: \"" + withoutSpaces + "\"");
    }
}
