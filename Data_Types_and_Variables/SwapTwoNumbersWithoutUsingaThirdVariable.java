// Write a Java program that declares two integer variables, assigns numeric values to them, and swaps their values without using a third variable. Print the values before and after swapping.

public class SwapTwoNumbersWithoutUsingaThirdVariable {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("Before swap: a = " + a + ", b = " + b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After swap: a = " + a + ", b = " + b);
    }
}
