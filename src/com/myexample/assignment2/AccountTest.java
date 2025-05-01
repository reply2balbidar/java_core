package com.zensar.assignment2;

public class AccountTest {

	public static void main(String[] args) {

		Account a1=new SavingAccount("9272HH222", 20000.00, 1000.00);
		Account a2=new CurrentAccount("1072709872", 10000.00, 500.00);
		
		System.out.println("Account Number: " +a1.getAccNo() + " Account Type: " + a1.getAcctype() + " Total Cash Balance " +a1.totalCash());
	
		System.out.println("Account Number: " +a2.getAccNo() + " Account Type: " + a2.getAcctype() + " Total Cash Balance " +a2.totalCash());

		
	}
}
