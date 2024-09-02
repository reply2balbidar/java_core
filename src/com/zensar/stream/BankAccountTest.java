package com.zensar.stream;

public class BankAccountTest {

	public static void main(String[] args) {

		Account account=new Account();
		CustomerWithdraw t1=new CustomerWithdraw(account,20);
		CustomerWithdraw t2=new CustomerWithdraw(account,40);
		CustomerDeposit t3=new CustomerDeposit(account,35);
		CustomerWithdraw t4=new CustomerWithdraw(account, 80);
		CustomerWithdraw t5=new CustomerWithdraw(account,40);
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
	}

}
