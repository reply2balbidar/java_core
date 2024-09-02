package com.zensar.assignment5Q2;

public class StringDemo {

	public static void main(String[] args) {

		String str="ABC";
		String str1=new String("ABC");
		
		if(str.equals(str1)) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
		if(str==str1) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
	}

}
