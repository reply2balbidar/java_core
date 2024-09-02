package com.zensar.assignment3;

public class Rectangle extends Shape{

	private double len;
	private double breath;
	
	public Rectangle(double len, double breath) {
		super();
		this.len = len;
		this.breath = breath;
	}

	@Override
	double draw() {
		return len*breath;
	}

}
