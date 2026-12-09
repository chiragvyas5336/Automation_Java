// Write a Java program that declares two integer arrays and prints all unique elements from both arrays combined using for loops. The union should not contain any duplicate elements.

public class FindtheUnionofTwoArrays {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4, 2};
        int[] second = {3, 4, 5, 6, 5};

        int[] union = new int[first.length + second.length];
        int unionCount = 0;

        for (int[] source : new int[][]{first, second}) {
            for (int value : source) {
                if (!contains(union, unionCount, value)) {
                    union[unionCount++] = value;
                }
            }
        }

        System.out.println("Union of the two arrays:");
        for (int i = 0; i < unionCount; i++) {
            System.out.print(union[i] + (i < unionCount - 1 ? " " : ""));
        }
        System.out.println();
    }

    static boolean contains(int[] arr, int length, int target) {
        for (int i = 0; i < length; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }
}
