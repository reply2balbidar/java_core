package com.zensar.assignment4Q3;

import java.util.Date;
import java.util.GregorianCalendar;

class Employees implements Cloneable {

	private Date dateOfBirth;

	public Employees() {
		dateOfBirth = new Date();
	}

	public Employees clone() throws CloneNotSupportedException {
		Employees emp = (Employees) super.clone();
		emp.dateOfBirth = (Date) dateOfBirth.clone();

		return emp;
	}

	public void dateOfBirth(int year, int month, int day) {

		Date dob = new GregorianCalendar(year, month - 1, day).getTime();
		dateOfBirth.setTime(dob.getTime());
	}

	public String toString() {
		return ("Employee[ Date Of Birth=" + dateOfBirth + "]");
	}
}

public class DeepCopy {

	public static void main(String[] args) {
		try {

			Employees emp1 = new Employees();

			emp1.dateOfBirth(2000, 1, 1);
			System.out.println("original= " + emp1);
			Employees emp2 = emp1.clone();
			System.out.println("After cloning " + emp2);
			
			emp2.dateOfBirth(2002, 12, 31);

			System.out.println("Clone After change : " + emp2);
			System.out.println("Original( After clone modified) :" + emp1);
			
		}

		catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
	}
}
