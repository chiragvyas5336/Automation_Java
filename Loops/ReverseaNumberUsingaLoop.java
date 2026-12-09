// Write a Java program that declares an integer variable, assigns a numeric value to it, and reverses the number using a while loop. Print the reversed number to the console.

public class ReverseaNumberUsingaLoop {
    public static void main(String[] args) {
        int number = 12345;
        int temp = Math.abs(number);
        int reversed = 0;

        while (temp > 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp /= 10;
        }

        if (number < 0) {
            reversed = -reversed;
        }

        System.out.println("Original number: " + number);
        System.out.println("Reversed number: " + reversed);
    }
}
