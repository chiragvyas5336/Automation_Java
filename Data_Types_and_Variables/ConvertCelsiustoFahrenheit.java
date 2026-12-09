// Write a Java program that declares a variable to store temperature in Celsius, converts it to Fahrenheit using the conversion formula, and prints the result to the console.

public class ConvertCelsiustoFahrenheit {
    public static void main(String[] args) {
        double celsius = 25.0;
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        System.out.println(celsius + " C = " + fahrenheit + " F");
    }
}
