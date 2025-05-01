package com.zensar.assignment2;

public class Labour extends Employee{

	private double salary;
	private double overTimePay;
	public Labour(String empname, double salary, double overTimePay) {
		super(empname, "Labour");
		this.salary = salary;
		this.overTimePay = overTimePay;
	}
	
	@Override
	public double calculateTotalsalary() {

		return salary+overTimePay;
	}
	
}
