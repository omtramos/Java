package entities;

public class Temperature {
	public double celsius;

	public double toFahrenheit() {
		return celsius * 9.0 / 5.0 + 32;
	}

	public double toKelvin() {
		return celsius + 273.15;
	}
}
