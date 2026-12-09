// Write a Java program that declares an integer variable, assigns a numeric value to it, and counts the total number of digits in the number using a while loop. Print the result to the console.

public class CounttheNumberofDigitsinaNumber {
    public static void main(String[] args) {
        int number = 987654;
        int temp = Math.abs(number);
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                temp /= 10;
                count++;
            }
        }

        System.out.println("Number of digits in " + number + ": " + count);
    }
}
