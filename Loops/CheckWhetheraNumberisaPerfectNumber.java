// Write a Java program that declares an integer variable, assigns a numeric value to it, and checks whether it is a perfect number or not using a for loop. A perfect number is a number whose sum of all proper divisors equals the number itself. Print the result to the console.

public class CheckWhetheraNumberisaPerfectNumber {
    public static void main(String[] args) {
        int number = 28;
        int sum = 0;

        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        if (number > 1 && sum == number) {
            System.out.println(number + " is a perfect number.");
        } else {
            System.out.println(number + " is not a perfect number.");
        }
    }
}
