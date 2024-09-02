package com.zensar.assignment4Q2;

public class Employee implements Sortable {

	private double salary;

	public Employee(double salary) {
		super();
		this.salary = salary;
	}

	@Override
	public boolean compare(Sortable s) {
		if(this.salary>((Employee)s).salary) 
			return true;
		return false;
	}

	@Override
	public String toString() {
		return "Employee [salary=" + salary + "]";
	}
}
