package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Account;

public class Program1 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Account account = new Account();

		System.out.print("Enter account holder: ");
		account.holder = sc.nextLine();
		System.out.print("Enter initial balance: ");
		account.balance = sc.nextDouble();

		System.out.println();
		System.out.println("Account data: " + account);

		System.out.println();
		System.out.print("Enter a deposit value: ");
		double amount = sc.nextDouble();
		account.deposit(amount);
		System.out.println();
		System.out.println("Updated account data: " + account);

		System.out.println();
		System.out.print("Enter a withdraw value: ");
		amount = sc.nextDouble();
		account.withdraw(amount);

		System.out.println();
		System.out.println("Updated account data: " + account);
		sc.close();

	}
}
