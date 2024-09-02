package com.zensar.stream;

public class Account {

	private double balance = 100;

	public synchronized void withdraw(double amount) {
		if (balance >= amount) {
			balance = balance - amount;
			System.out.println("Balance after withdrawal: " + balance);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		} else {
			System.out.println(" you can not withdraw " + amount);
			System.out.println("your balance is: " + balance);

			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public synchronized void deposite(double amount) {
		this.balance = this.balance - amount;
		try {

			Thread.sleep(500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public double getBalance() {
		return this.balance;
	}
}
