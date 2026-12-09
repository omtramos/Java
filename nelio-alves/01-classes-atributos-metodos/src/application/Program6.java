package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Car;

public class Program6 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Car carA, carB;
		carA = new Car();
		carB = new Car();

		System.out.println("Enter car A data:");
		System.out.print("Model: ");
		carA.model = sc.nextLine();
		System.out.print("Distance (km): ");
		carA.distance = sc.nextDouble();
		System.out.print("Fuel (liters): ");
		carA.fuel = sc.nextDouble();
		sc.nextLine();
		double consumptionA = carA.consumption();

		System.out.println("Enter car B data:");
		System.out.print("Model: ");
		carB.model = sc.nextLine();
		System.out.print("Distance (km): ");
		carB.distance = sc.nextDouble();
		System.out.print("Fuel (liters): ");
		carB.fuel = sc.nextDouble();
		double consumptionB = carB.consumption();

		System.out.println();
		System.out.printf("%s consumption: %.2f km/l%n", carA.model, consumptionA);
		System.out.printf("%s consumption: %.2f km/l%n", carB.model, consumptionB);

		if (consumptionA > consumptionB) {
			System.out.println("More economical: " + carA.model);
		} else {
			System.out.println("More economical: " + carB.model);
		}

		sc.close();
	}
}
