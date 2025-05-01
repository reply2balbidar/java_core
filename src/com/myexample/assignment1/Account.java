package com.zensar.assignment1;

public class Account {

	private String accNo;
	private String accType;
	private double accBalance;
	public Account(String accNo, String accType, double accBalance) {
		super();
		this.accNo = accNo;
		this.accType = accType;
		this.accBalance = accBalance;
	}
	public void deposit(double amount) {
        if (amount > 0) {
        	accBalance += amount;
            System.out.println("Deposited: " + amount + ". New balance: " + accBalance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= accBalance) {
        	accBalance -= amount;
            System.out.println("Withdrew: " + amount + ". New balance: " + accBalance);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    public void print() {
    	
    	System.out.println("AccNo :" + this.accNo + " AccType" + this.accType + "AccBalance : " + this.accBalance);
    }
}
