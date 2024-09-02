package com.zensar.assignment7;

import java.util.HashMap;
import java.util.Map;

class Employee{
	private int empno;
	private String empname;
	public Employee(int empno, String empname) {
		super();
		this.empno = empno;
		this.empname = empname;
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
	@Override
	public int hashCode() {
		return 1;
	}
	@Override
	public boolean equals(Object obj) {
		Employee emp = (Employee) obj;
		if(this.empno==emp.getEmpno() && this.empname==emp.getEmpname())
			return true;
		return true;
	}
	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", empname=" + empname + "]";
	}
}
public class Assignment7Q5 {

	public static void main(String[] args) {
		Map<Employee, Integer> map=new HashMap<>();
		map.put(new Employee(111, "XYZ"), 2);
		map.put(new Employee(112, "LMN"), 5);
		map.put(new Employee(113, "ABC"), 2);
		
		System.out.println(map.get(new Employee(112, "LMN")));
		// trying to fetch the second value from map but i will get the first value;
	}
}
