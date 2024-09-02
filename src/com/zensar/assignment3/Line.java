package com.zensar.assignment3;

public class Line extends Shape{

	private double len;
	
	public Line(double len) {
		super();
		this.len = len;
	}
	@Override
	double draw() {

		return len;
	}

}
