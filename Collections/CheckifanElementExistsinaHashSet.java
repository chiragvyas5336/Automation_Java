// Write a Java program that creates a HashSet of strings, adds multiple values to it, and checks whether a specific element exists using the contains() method. Print the result to the console.

import java.util.HashSet;

public class CheckifanElementExistsinaHashSet {
    public static void main(String[] args) {
        HashSet<String> fruits = new HashSet<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Mango");
        fruits.add("Orange");

        String target = "Mango";
        boolean exists = fruits.contains(target);

        System.out.println("Does '" + target + "' exist in the HashSet? " + exists);
    }
}


