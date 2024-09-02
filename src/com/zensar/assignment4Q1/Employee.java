package com.zensar.assignment4Q1;

public class Employee implements Printable{

	private int empno;
	private String empname;
	private double salary;
	
	
	public Employee(int empno, String empname, double salary) {
		super();
		this.empno = empno;
		this.empname = empname;
		this.salary = salary;
	}


	public int getEmpno() {
		return empno;
	}


	public void setEmpno(int empno) {
		this.empno = empno;
	}


	public String getEmpname() {
		return empname;
	}


	public void setEmpname(String empname) {
		this.empname = empname;
	}


	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}


	@Override
	public void print() {
		System.out.println("Emp No: " +getEmpno() + " Emp Name: " + getEmpname() + " Emp Salary: " +getSalary());
	}

}
