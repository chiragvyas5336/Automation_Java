// Write a Java program that declares variables for principal amount, rate of interest, and time period, calculates the simple interest using the formula, and prints the result to the console.

public class FindSimpleInterest {
    public static void main(String[] args) {
        double principal = 5000.0;
        double rate = 6.5;
        double time = 2.0;

        double simpleInterest = (principal * rate * time) / 100;

        System.out.println("Simple Interest: " + simpleInterest);
    }
}
