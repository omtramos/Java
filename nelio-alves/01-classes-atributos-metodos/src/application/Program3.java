package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Temperature;

public class Program3 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Temperature temperature = new Temperature();

		System.out.print("Enter temperature in Celsius: ");
		temperature.celsius = sc.nextDouble();
		double fahrenheit = temperature.toFahrenheit();
		double kelvin = temperature.toKelvin();

		System.out.println();
		System.out.printf("Celsius: %.2f%n", temperature.celsius);
		System.out.printf("Fahrenheit: %.2f%n", fahrenheit);
		System.out.printf("Kelvin: %.2f%n", kelvin);

		sc.close();
	}
}
