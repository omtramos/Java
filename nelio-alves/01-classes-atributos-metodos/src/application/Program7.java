package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Reservation;

public class Program7 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Reservation reservation = new Reservation();

		System.out.print("Guest name: ");
		reservation.guestName = sc.nextLine();
		System.out.print("Daily rate: ");
		reservation.dailyRate = sc.nextDouble();
		System.out.print("Nights: ");
		reservation.nights = sc.nextInt();

		System.out.println();
		System.out.println("Reservation: " + reservation);

		System.out.println();
		System.out.print("How many nights to extend? ");
		int extranights = sc.nextInt();
		reservation.extendStay(extranights);

		System.out.println();
		System.out.println("Updated reservation: " + reservation);

		sc.close();
	}
}
