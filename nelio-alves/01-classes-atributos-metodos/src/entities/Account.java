package entities;

public class Account {
	public String holder;
	public double balance;
	public static final double WITHDRAW_FEE = 5.0;
	
	public void deposit(double amount) {
    	this.balance += amount;
    }

	public void withdraw(double amount){
		balance -= amount + WITHDRAW_FEE;
	}
	
	public String toString() {
		return holder + ", Balance: $ " + String.format("%.2f", balance);
	}
    }
