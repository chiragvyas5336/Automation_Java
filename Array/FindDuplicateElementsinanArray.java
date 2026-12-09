// Write a Java program that declares an integer array with duplicate values and finds all duplicate elements using nested for loops. Print all duplicate elements to the console.

public class FindDuplicateElementsinanArray {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 20, 40, 10, 50, 20};

        System.out.println("Duplicate elements:");
        for (int i = 0; i < numbers.length; i++) {
            boolean alreadyChecked = false;
            for (int k = 0; k < i; k++) {
                if (numbers[i] == numbers[k]) {
                    alreadyChecked = true;
                    break;
                }
            }
            if (alreadyChecked) {
                continue;
            }

            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.println(numbers[i]);
                    break;
                }
            }
        }
    }
}
