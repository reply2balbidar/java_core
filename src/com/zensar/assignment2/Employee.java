package com.zensar.assignment2;

public class Employee {

	private String empname;
	private String role;
	
	public Employee(String empname, String role) {
		super();
		this.empname = empname;
		this.role = role;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	public double calculateTotalsalary() {
		return 0;
		
	}
}
