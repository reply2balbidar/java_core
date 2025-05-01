package com.zensar.assignment2;

public class Manager extends Employee{

	private double salary;
	private double incentive;
	
	public Manager(String empname, double salary, double incentive) {
		super(empname, "Manager");
		this.salary = salary;
		this.incentive = incentive;
	}
	
	@Override
	public double calculateTotalsalary() {

		return salary+incentive;
	}
}