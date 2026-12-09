// Write a Java program that declares two integer variables, assigns numeric values to them, and finds their Greatest Common Divisor (GCD) also known as HCF using a for loop. Print the result to the console.

public class FindGCDofTwoNumbersUsingaLoop {
    public static void main(String[] args) {
        int first = 36;
        int second = 60;

        int absFirst = Math.abs(first);
        int absSecond = Math.abs(second);

        int gcd;
        if (absFirst == 0 || absSecond == 0) {
            gcd = Math.max(absFirst, absSecond);
        } else {
            gcd = 1;
            int min = Math.min(absFirst, absSecond);
            for (int i = min; i >= 1; i--) {
                if (absFirst % i == 0 && absSecond % i == 0) {
                    gcd = i;
                    break;
                }
            }
        }

        System.out.println("GCD of " + first + " and " + second + ": " + gcd);
    }
}
