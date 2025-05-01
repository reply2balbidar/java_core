package com.zensar.stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Student {

	private int rollNo;
	private String sname;
	private int marks;
	public Student(int rollNo, String sname, int marks) {
		super();
		this.rollNo = rollNo;
		this.sname = sname;
		this.marks = marks;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", sname=" + sname + ", marks=" + marks + "]";
	}
	
	public static void main(String[] args) {
		ArrayList<Student> studentList=new ArrayList<>();
		studentList.add(new Student(101, "Kumud", 89));
		studentList.add(new Student(102, "Bedanshi", 90));
		studentList.add(new Student(103, "Vaibhav", 89));
		studentList.add(new Student(104, "Balbindar", 84));
		studentList.add(new Student(105, "Geeta", 70));
		studentList.add(new Student(106, "Rose", 69));
		studentList.add(new Student(107, "Mukesh", 69));
		
	Entry<Integer, List<String>> map=	studentList.stream().collect(Collectors.groupingBy(Student::getMarks,
				Collectors.mapping(Student::getSname, Collectors.toList())))
			.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByKey())).collect(Collectors.toList()).get(1);

	  System.out.println(map);
	  
	List<Student> list= studentList.stream().sorted(Comparator.comparing(Student::getSname)).collect(Collectors.toList());
	   System.out.println(list);
	 
	   List<Student> li= studentList.stream().filter(s->s.getRollNo()>=103 && s.getMarks()>80).collect(Collectors.toList());
	   System.out.println(li);
	}
}
