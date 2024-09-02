package com.zensar.assignment2;

public class EmployeeTest {

	public static void main(String[] args) {

		Employee emp1=new Manager("Balbindar", 5000, 300);
		Employee emp2=new Labour("Balbindar", 2000, 500);
		
		System.out.println("Emp Name : " +emp1.getEmpname() + " Emp Role : " + emp1.getRole() + " Total salary : " + emp1.calculateTotalsalary());
		System.out.println("Emp Name : " +emp2.getEmpname() + " Emp Role : " + emp2.getRole() + " Total salary : " + emp2.calculateTotalsalary());

	}
}
