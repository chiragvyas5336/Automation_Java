// Write a Java program that demonstrates operator precedence by evaluating expressions with multiple operators and printing the results. Show how operator precedence affects the final output.

public class EvaluateOutputBasedonOperatorPrecedence {
    public static void main(String[] args) {
        int result1 = 10 + 5 * 2;
        int result2 = (10 + 5) * 2;
        int result3 = 20 - 4 / 2 + 3 * 2;

        System.out.println("10 + 5 * 2 = " + result1 + " (* evaluated before +)");
        System.out.println("(10 + 5) * 2 = " + result2 + " (parentheses override precedence)");
        System.out.println("20 - 4 / 2 + 3 * 2 = " + result3 + " (/ and * evaluated before - and +)");
    }
}
