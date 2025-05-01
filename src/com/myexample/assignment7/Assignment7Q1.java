package com.zensar.assignment7;

import java.util.Iterator;
import java.util.TreeSet;

class Person {
	private double weight;
	private double height;
	private String name;
	public Person(double weight, double height, String name) {
		this.weight = weight;
		this.height = height;
		this.name = name;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public double getHeight() {
		return height;
	}
	public void setHeight(double height) {
		this.height = height;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Person [weight=" + weight + ", height=" + height + ", name=" + name + "]";
	}
}
public class Assignment7Q1 {

	public static void main(String[] args) {
    // TreeSet<Person> treeSet=new TreeSet<>(new WeightComparator());
     TreeSet<Person> treeSet=new TreeSet<>(new NameComparator());
     treeSet.add(new Person(56, 5.9, "ABC"));
     treeSet.add(new Person(56, 5.1, "LMN"));
     treeSet.add(new Person(70, 5.8, "XYZ"));
     treeSet.add(new Person(69, 6.2, "PQR"));
     Iterator<Person> it=treeSet.iterator();
     while(it.hasNext()) {
    	  Person p=it.next();
    	  System.out.println(p);
     }
	}
}
