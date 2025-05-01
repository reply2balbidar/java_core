package com.zensar.stream;

public class CustomerWithdraw extends Thread{

	Account account;
    double amount;
	public CustomerWithdraw(Account account, double amount) {
		super();
		this.account = account;
		this.amount = amount;
	}

	@Override
	public void run() {
		account.withdraw(amount);
	}

}
