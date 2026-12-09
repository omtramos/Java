package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Order;

public class Program5 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Order order = new Order();

		System.out.print("Product name: ");
		order.productName = sc.nextLine();
		System.out.print("Unit price: ");
		order.unitPrice = sc.nextDouble();
		System.out.print("Quantity: ");
		order.quantity = sc.nextInt();
		System.out.print("Discount (%): ");
		order.discountPercentage = sc.nextDouble();

		System.out.println();
		System.out.println("ORDER SUMMARY:");
		System.out.println(order);

		sc.close();
	}
}
