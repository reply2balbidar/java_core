package com.zensar.assignment7;

import java.util.HashMap;
import java.util.Map;

class Dates {
	private Integer day;
	private Integer month;
	private Integer year;
	public Dates(Integer day, Integer month, Integer year) {
		super();
		this.day = day;
		this.month = month;
		this.year = year;
	}
	public Integer getDay() {
		return day;
	}
	public void setDay(Integer day) {
		this.day = day;
	}
	public Integer getMonth() {
		return month;
	}
	public void setMonth(Integer month) {
		this.month = month;
	}
	public Integer getYear() {
		return year;
	}
	public void setYear(Integer year) {
		this.year = year;
	}
	@Override
	public int hashCode() {
		return 1;
	}
	@Override
	public boolean equals(Object obj) {
		Dates date = (Dates)obj;
		if(this.day==date.day && this.month==date.month)
		return true;
		return false;
	}
}
 public class Assignment7Q4 {

	 public static void main(String[] args) {
		
		 Map<Dates, String> map=new HashMap<>();
		 map.put(new Dates(10, 5, 2011), "TOM");
		 map.put(new Dates(10, 5, 2015), "JERRY");
		 map.put(new Dates(29, 11, 2014), "IVAN");
		 
		 System.out.println(map.get(new Dates(10, 5, 2011)));
		 System.out.println(map.get(new Dates(10, 5, 2015)));
	}
 }
