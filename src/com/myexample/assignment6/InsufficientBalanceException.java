package com.zensar.assignment6;

public class InsufficientBalanceException extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String errorMessage;
	
	public InsufficientBalanceException() {
		this.errorMessage="";
	}

	public InsufficientBalanceException(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	@Override
	public String toString() {
		return "Insufficient Balance " +this.errorMessage;
	}
}
