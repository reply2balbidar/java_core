package com.zensar.assignment11;

@FunctionalInterface
interface Calculation{
	
	int calculate(int a, int b);
}
public class Assignment11Q1 {

	public static void main(String[] args) {
		
		Calculation Addition = (a,b) -> a+b;
		int add=Addition.calculate(2, 6);
		System.out.println(add);
		
		Calculation Substraction = (a,b) -> a-b;
		int sub=Substraction.calculate(2, 6);
		System.out.println(sub);
		
		Calculation Multiplecation = (a,b) -> a*b;
		int mul=Multiplecation.calculate(2, 6);
		System.out.println(mul);
		
		Calculation Division = (a,b) -> a/b;
		int div=Division.calculate(10, 4);
		System.out.println(div);
		
	}
}
