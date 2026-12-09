// Write a Java program that declares three integer variables to store the three angles of a triangle and checks whether they form a valid triangle or not using if-else statements. A triangle is valid if the sum of all three angles equals 180 degrees and all angles are greater than 0. Print the result to the console.

public class CheckTriangleValidityUsing3Angles {
    public static void main(String[] args) {
        int angle1 = 60;
        int angle2 = 70;
        int angle3 = 50;

        if (angle1 > 0 && angle2 > 0 && angle3 > 0 && (angle1 + angle2 + angle3 == 180)) {
            System.out.println("The angles form a valid triangle.");
        } else {
            System.out.println("The angles do not form a valid triangle.");
        }
    }
}
