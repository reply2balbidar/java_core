package com.zensar.assignment3;

public class Cube extends Shape{

	private double radius;
	
	public Cube(double radius) {
		super();
		this.radius = radius;
	}


	@Override
	double draw() {

		return 3.14*radius*radius;
	}

}
