package com.zensar.assignment7;

import java.util.Iterator;
import java.util.TreeSet;

public class Date implements Comparable<Date>{

	private Integer day;
	private Integer month;
	private Integer year;
	public Date(Integer day, Integer month, Integer year) {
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
	public String toString() {
		return "Date [day=" + day + ", month=" + month + ", year=" + year + "]";
	}
	@Override
	public int compareTo(Date o) {
       if(this.day==o.getDay()) {
		return 0;
       }else if(this.day>o.getDay()){
    	 return 1;  
       }else {
    	   return -1;
       }
	}
}
class CollectionTest{
	public static void main(String[] args) {
		TreeSet<Date> treeSet=new TreeSet<>();
		treeSet.add(new Date(12, 5, 2009));
		treeSet.add(new Date(5, 11, 2009));
		treeSet.add(new Date(21, 9, 2009));
		treeSet.add(new Date(27, 10, 2009));
		treeSet.add(new Date(3, 4, 2009));
		Iterator<Date> it=treeSet.iterator();
		while(it.hasNext()) {
			Date date=it.next();
			System.out.println(date);
		}
	}
}
