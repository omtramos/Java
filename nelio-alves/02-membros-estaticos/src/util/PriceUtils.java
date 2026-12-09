package util;

public class PriceUtils {
	public static final double MAX_DISCOUNT = 30.0;

	public static double validDiscount(double percentage) {
		if (percentage > MAX_DISCOUNT) {
			return MAX_DISCOUNT;
		} else {
			return percentage;
		}
	}

	public static double applyDiscount(double price, double percentage) {
		return price - (price * (percentage / 100.00));
	}

}
