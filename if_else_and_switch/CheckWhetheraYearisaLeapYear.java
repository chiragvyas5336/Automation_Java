// Write a Java program that declares an integer variable to store a year and checks whether it is a leap year or not using if-else statements. Print the result to the console.

public class CheckWhetheraYearisaLeapYear {
    public static void main(String[] args) {
        int year = 2024;

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }
}
