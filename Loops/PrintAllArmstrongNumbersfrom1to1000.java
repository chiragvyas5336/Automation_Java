// Write a Java program that uses a for loop to find and print all Armstrong numbers between 1 and 1000.

public class PrintAllArmstrongNumbersfrom1to1000 {
    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 and 1000:");
        for (int num = 1; num <= 1000; num++) {
            if (isArmstrong(num)) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    static boolean isArmstrong(int num) {
        int digits = String.valueOf(num).length();
        int temp = num;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, digits);
            temp /= 10;
        }

        return sum == num;
    }
}
