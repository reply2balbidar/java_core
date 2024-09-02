package com.zensar.assignment4Q1;

public class Circle implements Printable{

	private double radius;
	
	public Circle(double radius) {
		super();
		this.radius = radius;
	}
	public void setRadius(double radius) {
		this.radius = radius;
	}
	public double getRadius() {
		return 3.14*radius*radius;
		
	}
	@Override
	public void print() {
		System.out.println("Cicle Radius: " +getRadius());
	}

}
