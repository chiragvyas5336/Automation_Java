// Write a Java program that creates a basic calculator using a switch statement that performs addition, subtraction, multiplication, and division based on an operator. Handle division by zero safely using an if-else check inside the division case.

public class CreateaCalculatorUsingSwitchWithSafeDivisionHandling {
    public static void main(String[] args) {
        calculate(20, 5, '+');
        calculate(20, 0, '/');
    }

    static void calculate(double num1, double num2, char operator) {
        switch (operator) {
            case '+':
                System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
                break;
            case '-':
                System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
                break;
            case '*':
                System.out.println(num1 + " * " + num2 + " = " + (num1 * num2));
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                } else {
                    System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
                }
                break;
            default:
                System.out.println("Invalid operator: " + operator);
        }
    }
}
