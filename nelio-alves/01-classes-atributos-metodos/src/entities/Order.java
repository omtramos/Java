package entities;

public class Order {
	public String productName;
	public double unitPrice;
	public int quantity;
	public double discountPercentage;

	public double subtotal() {
		return unitPrice * quantity;
	}

	public double discountValue() {
		return subtotal() * discountPercentage / 100.0;
	}

	public double total() {
		return subtotal() - discountValue();
	}

	public String toString() {
		return "Product: " + productName + "\n" + "Subtotal: $ " + String.format("%.2f", subtotal()) + "\n"
				+ "Discount: $ " + String.format("%.2f", discountValue()) + "\n" + "Total: $ "
				+ String.format("%.2f", total());
	}
}
