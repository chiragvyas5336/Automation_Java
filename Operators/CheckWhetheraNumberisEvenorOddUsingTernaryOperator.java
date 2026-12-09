// Write a Java program that declares an integer variable, assigns a numeric value to it, and checks whether the number is even or odd using the ternary operator. Print the result to the console.

public class CheckWhetheraNumberisEvenorOddUsingTernaryOperator {
    public static void main(String[] args) {
        int number = 17;

        String result = (number % 2 == 0) ? "Even" : "Odd";

        System.out.println(number + " is " + result + ".");
    }
}
