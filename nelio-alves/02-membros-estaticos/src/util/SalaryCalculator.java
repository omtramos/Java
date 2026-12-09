package util;

public class SalaryCalculator {
	public static final double INSS_RATE = 11.0;

	public static double inss(double grossSalary) {
		return grossSalary * (INSS_RATE / 100.00);
	}

	public static double netSalary(double grossSalary) {
		return grossSalary - inss(grossSalary);
	}

}
