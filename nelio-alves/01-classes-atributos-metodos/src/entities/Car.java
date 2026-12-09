package entities;

public class Car {
	public String model;
	public double distance;
	public double fuel;

	public double consumption() {
		return distance / fuel;
	}

}
