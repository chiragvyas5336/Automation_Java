// Write a Java program that declares an integer variable to store a student's marks and calculates the grade using nested if-else statements based on the following criteria

public class CalculateGradeBasedonMarksUsingNestedifelse {
    public static void main(String[] args) {
        int marks = 85;

        if (marks >= 0 && marks <= 100) {
            if (marks >= 90) {
                System.out.println("Marks: " + marks + " -> Grade: A");
            } else {
                if (marks >= 75) {
                    System.out.println("Marks: " + marks + " -> Grade: B");
                } else {
                    if (marks >= 60) {
                        System.out.println("Marks: " + marks + " -> Grade: C");
                    } else if (marks >= 40) {
                        System.out.println("Marks: " + marks + " -> Grade: D");
                    } else {
                        System.out.println("Marks: " + marks + " -> Grade: F");
                    }
                }
            }
        } else {
            System.out.println("Invalid marks: " + marks);
        }
    }
}
