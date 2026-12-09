// Write a Java program that declares an integer variable, assigns a numeric value to it, and checks whether it is an Armstrong number or not using a while loop. Print the result to the console.

public class CheckWhetheraNumberisanArmstrongNumber {
    public static void main(String[] args) {
        int number = 153;
        int digits = String.valueOf(Math.abs(number)).length();
        int temp = number;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, digits);
            temp /= 10;
        }

        if (number >= 0 && sum == number) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }
    }
}
