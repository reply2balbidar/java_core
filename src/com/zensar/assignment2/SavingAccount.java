package com.zensar.assignment2;

public class SavingAccount extends Account{

	private double balance;
	private double fixedDeposite;
	
	public SavingAccount(String accNo, double balance, double fixedDeposite) {
		super(accNo, "Saving Account");
		this.balance = balance;
		this.fixedDeposite = fixedDeposite;
	}
	
	@Override
	public double totalCash() {
		return balance+fixedDeposite;
	}
}
