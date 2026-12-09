// Write a Java program that declares two integer arrays and finds all common elements between them using nested for loops. Print all intersection elements to the console.

public class FindtheIntersectionofTwoArrays {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4, 5, 2};
        int[] second = {3, 4, 5, 6, 7, 3};

        System.out.println("Intersection elements:");
        for (int i = 0; i < first.length; i++) {
            boolean alreadyChecked = false;
            for (int k = 0; k < i; k++) {
                if (first[i] == first[k]) {
                    alreadyChecked = true;
                    break;
                }
            }
            if (alreadyChecked) {
                continue;
            }

            for (int j = 0; j < second.length; j++) {
                if (first[i] == second[j]) {
                    System.out.println(first[i]);
                    break;
                }
            }
        }
    }
}
