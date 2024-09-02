package com.zensar.assignment1;

public class ComplexNumber {

	private int real;
	private int imagenary;
	
	public ComplexNumber(int real, int imagenary) {
		this.real = real;
		this.imagenary = imagenary;
	}
	
	public void print() {
		
		System.out.println("real" +this.real +"imagenary" +this.imagenary);
	}
	
	public ComplexNumber add(ComplexNumber cn1, ComplexNumber cn2) {
		ComplexNumber cn=new ComplexNumber(0, 0);
		cn.real=cn1.real + cn2.real;
		cn.imagenary= cn1.imagenary + cn2.imagenary;
		return cn;
	}
	public ComplexNumber substract(ComplexNumber cn1, ComplexNumber cn2) {
		ComplexNumber cn=new ComplexNumber(0, 0);
		cn.real=cn1.real - cn2.real;
		cn.imagenary= cn1.imagenary - cn2.imagenary;
		return cn;
	}
	public ComplexNumber muitly(ComplexNumber cn1, ComplexNumber cn2) {
		ComplexNumber cn=new ComplexNumber(0, 0);
		cn.real=cn1.real * cn2.real;
		cn.imagenary= cn1.imagenary * cn2.imagenary;
		return cn;
	}
}
