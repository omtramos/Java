package application;

import java.util.Locale;
import java.util.Scanner;

import util.SalaryCalculator;

public class Program3 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Gross salary: ");
		double grossSalary = sc.nextDouble();
		double inssValue = SalaryCalculator.inss(grossSalary);
		double net = SalaryCalculator.netSalary(grossSalary);

		System.out.println();
		System.out.printf("INSS (%.0f%%): $ %.2f%n", SalaryCalculator.INSS_RATE, inssValue);
		System.out.printf("Net salary: $ %.2f%n", net);

		sc.close();
	}

}
