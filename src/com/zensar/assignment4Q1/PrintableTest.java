package com.zensar.assignment4Q1;

public class PrintableTest {
	
	public static void printAll(Printable p []) {
		for(int i=0; i<p.length; i++) {
			p[i].print();
		}
	}

	public static void main(String[] args) {

		Printable[] p=new Printable[2];
		p[0]=new Employee(2863, "Rose", 20000);
		p[1]=new Circle(22);
		printAll(p);
		
	}
}
