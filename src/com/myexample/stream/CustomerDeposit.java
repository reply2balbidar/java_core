package com.zensar.stream;

public class CustomerDeposit extends Thread{

	Account account;
    double amount;
	public CustomerDeposit(Account account, double amount) {
		super();
		this.account = account;
		this.amount = amount;
	}

	@Override
	public void run() {
		account.deposite(amount);
	}


}
