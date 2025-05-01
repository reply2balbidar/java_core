package com.zensar.assignment6;

public class Account {

	private double balance = 2000.00;

	public Account() {
	}
	public Account(double balance) {
		super();
		this.balance = balance;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void withdraw(double amount) throws InsufficientBalanceException {

		if (this.balance == 0 && this.balance < amount) {
			throw new InsufficientBalanceException("Invalid Amount enter " + this.balance);
		}else {
			this.balance=this.balance-amount;
		}
	}
	public static void main(String[] args) {
		Account a=new Account();
		try {
			a.withdraw(3000);
		} catch (InsufficientBalanceException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
