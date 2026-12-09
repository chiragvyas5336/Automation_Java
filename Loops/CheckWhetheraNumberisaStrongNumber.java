// Write a Java program that declares an integer variable, assigns a numeric value to it, and checks whether it is a strong number or not. A strong number is a number where the sum of the factorials of its digits equals the number itself. Print the result to the console.

public class CheckWhetheraNumberisaStrongNumber {
    public static void main(String[] args) {
        int number = 145;
        int temp = number;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        if (number > 0 && sum == number) {
            System.out.println(number + " is a strong number.");
        } else {
            System.out.println(number + " is not a strong number.");
        }
    }

    static int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
