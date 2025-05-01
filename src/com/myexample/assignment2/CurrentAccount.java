package com.zensar.assignment2;

public class CurrentAccount extends Account{

	private double balance;
	private double cashCredit;
	
	public CurrentAccount(String accNo, double balance, double cashCredit) {
		super(accNo, "Current Account");
		this.balance = balance;
		this.cashCredit = cashCredit;
	}

	@Override
	public double totalCash() {

		return balance+cashCredit;
	}
}
