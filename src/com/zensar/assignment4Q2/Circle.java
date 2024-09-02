package com.zensar.assignment4Q2;

public class Circle implements Sortable {

	private double radius;

	public Circle(double radius) {
		super();
		this.radius = radius;
	}
	@Override
	public boolean compare(Sortable s) {
		if(this.radius>((Circle)s).radius) 
			return true;
		return false;
	}
	@Override
	public String toString() {
		return "Circle [radius=" + radius + "]";
	}
}