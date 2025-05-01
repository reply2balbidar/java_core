package com.zensar.assignment4Q3;

import java.util.Date;
import java.util.GregorianCalendar;

class Employee implements Cloneable{
	
	 Date date_of_birth;

	public Employee() {
		date_of_birth = new Date();
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	public void setDate_of_birth(int year, int month,int days) {
		Date date=new GregorianCalendar(year, month - 1, days).getTime();
		date_of_birth.setTime(date.getTime());
	}
	@Override
	public String toString() {
		return "Employee [date_of_birth=" + date_of_birth + "]";
	}
	
}
public class ShallowCopy {

	public static void main(String[] args) throws CloneNotSupportedException {
		Employee emp1=new Employee();
		emp1.setDate_of_birth(2004, 11, 27);
		Employee emp2=(Employee)emp1.clone();
		emp2.setDate_of_birth(2018, 04, 06);
		System.out.println(emp1);
		System.out.println(emp2);
	}
	
}
