package util;

public class UnitConverter {
	public static final double KM_TO_MILES = 0.621371;

	public static double kmToMiles(double km) {
		return km * KM_TO_MILES;
	}

	public static double milesToKm(double miles) {
		return miles / KM_TO_MILES;
	}
}
