// Write a Java program that uses nested for loops to find and print all prime numbers from 1 to a given number N.

public class PrintAllPrimeNumbersfrom1toN {
    public static void main(String[] args) {
        int n = 50;

        System.out.println("Prime numbers from 1 to " + n + ":");
        for (int num = 2; num <= n; num++) {
            boolean isPrime = true;
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}
