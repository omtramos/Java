package application;

import java.util.Locale;
import java.util.Scanner;

import util.UnitConverter;

public class Program2 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter distance in km: ");
		double km = sc.nextDouble();
		double resultMiles = UnitConverter.kmToMiles(km);
		System.out.printf("%.2f km = %.2f miles%n", km, resultMiles);

		System.out.println();
		System.out.print("Enter distance in miles: ");
		double miles = sc.nextDouble();
		double resultKm = UnitConverter.milesToKm(miles);
		System.out.printf("%.2f miles = %.2f km%n", miles, resultKm);
		sc.close();
	}
}
