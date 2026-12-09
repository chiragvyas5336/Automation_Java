// Write a Java program that creates a custom exception class InvalidAgeException and throws it when an age less than 18 is provided. Handle the custom exception using try-catch and print the custom error message.

public class CreateandUseaCustomExceptioninJava {
    public static void main(String[] args) {
        int age = 15;

        try {
            validateAge(age);
            System.out.println("Age is valid: " + age);
        } catch (InvalidAgeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }

    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Invalid age (" + age + "): Age must be 18 or older.");
        }
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
