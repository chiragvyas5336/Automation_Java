// Write a Java program that creates a file named data.txt and writes the text "Hello Student" into it using FileWriter. Handle the IOException using try-catch and close the file after writing.

import java.io.FileWriter;
import java.io.IOException;

public class CreateaFileandWriteDatatoIt {
    public static void main(String[] args) {
        FileWriter writer = null;

        try {
            writer = new FileWriter("data.txt");
            writer.write("Hello Student");
            System.out.println("Successfully wrote \"Hello Student\" to data.txt.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                    System.out.println("File closed.");
                } catch (IOException e) {
                    System.out.println("Failed to close the file: " + e.getMessage());
                }
            }
        }
    }
}
