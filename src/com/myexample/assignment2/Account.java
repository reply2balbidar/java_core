package com.zensar.assignment2;

public class Account {

	private String accNo;
	private String acctype;
	
	public Account(String accNo, String acctype) {
		super();
		this.accNo = accNo;
		this.acctype = acctype;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public String getAcctype() {
		return acctype;
	}

	public void setAcctype(String acctype) {
		this.acctype = acctype;
	}
	public double totalCash() {
		return 0.0;
	}
}
