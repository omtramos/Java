package entities;

public class Reservation {
	public String guestName;
	public double dailyRate;
	public int nights;
	public static final double PORCENTAGE = 10.0;

	public double subtotal() {
		return dailyRate * nights;
	}

	public double discount() {
		if (nights >= 7) {
			return subtotal() * PORCENTAGE / 100.00;
		} else {
			return 0;
		}
	}

	public double total() {
		return subtotal() - discount();
	}

	public void extendStay(int extraNights) {
		nights += extraNights;
	}

	public String toString() {
		return guestName + ", " + nights + " nights, Subtotal: $ " + String.format("%.2f", subtotal())
				+ ", Discount: $ " + String.format("%.2f", discount()) + ", Total: $ " + String.format("%.2f", total());
	}

}
