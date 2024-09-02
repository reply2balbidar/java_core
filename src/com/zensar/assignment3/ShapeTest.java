package com.zensar.assignment3;

public class ShapeTest {

	public static void main(String[] args) {

		Shape shape1=new Line(56);
		shape1.draw();
		Shape shape2=new Rectangle(10,20);
		shape2.draw();
		Shape shape3=new Cube(56);
		shape3.draw();
	}

}
