package com.zensar.assignment1;

public class Date {

	private int day;
	private int month;
	private int year;
	
	public Date() {
		this.day = 20;
		this.month = 10;
		this.year = 2023;
	}

	public Date(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}

	public int getDay() {
		return day;
	}

	public void setDay(int day) {
		this.day = day;
	}

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}
	
	public void print() {
		System.out.println(this.day +":" +this.month +":" +this.year);
	}
	
	public void swap(Date dt1, Date dt2) {
		Date temp;
		temp=dt1;
		dt1=dt2;
		dt2=temp;
		dt1.print();
		dt2.print();
	}
}
