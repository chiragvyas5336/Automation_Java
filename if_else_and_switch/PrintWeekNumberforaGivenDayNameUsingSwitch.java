// Write a Java program that declares a String variable to store a day name and prints its corresponding week number using a switch statement with String. For example input Tuesday should output 2.

public class PrintWeekNumberforaGivenDayNameUsingSwitch {
    public static void main(String[] args) {
        String dayName = "Tuesday";
        int weekNumber;

        switch (dayName.toLowerCase()) {
            case "monday":
                weekNumber = 1;
                break;
            case "tuesday":
                weekNumber = 2;
                break;
            case "wednesday":
                weekNumber = 3;
                break;
            case "thursday":
                weekNumber = 4;
                break;
            case "friday":
                weekNumber = 5;
                break;
            case "saturday":
                weekNumber = 6;
                break;
            case "sunday":
                weekNumber = 7;
                break;
            default:
                System.out.println("Invalid day name: " + dayName);
                return;
        }

        System.out.println(dayName + " -> " + weekNumber);
    }
}
