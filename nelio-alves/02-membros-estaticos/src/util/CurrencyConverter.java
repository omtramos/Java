package util;

public class CurrencyConverter {
	public static final double IOF = 6.0;

	public static double dollarToReal(double price, double quantity) {
		return price * quantity * (1 + IOF / 100.00);
	}
}
