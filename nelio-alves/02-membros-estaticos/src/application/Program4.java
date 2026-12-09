package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Product;
import util.PriceUtils;

public class Program4 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Product product = new Product();

		System.out.print("Product name: ");
		product.name = sc.nextLine();
		System.out.print("Price: ");
		product.price = sc.nextDouble();
		System.out.print("Discount (%): ");
		double percentage = sc.nextDouble();
		double discount = PriceUtils.validDiscount(percentage);
		double finalPrice = PriceUtils.applyDiscount(product.price, discount);

		System.out.println();
		if (discount != percentage) {

			System.out.printf("Discount above the limit! Applying %.1f%%%n", PriceUtils.MAX_DISCOUNT);
		}
		System.out.printf("%s: $ %.2f -> $ %.2f (%.1f%% off)%n", product.name, product.price, finalPrice, discount);
		sc.close();

	}
}
