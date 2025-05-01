package com.zensar.assignment5Q2;

public class BannerExample {

	public static void main(String[] args) throws InterruptedException {

		StringBuilder sb=new StringBuilder("Welcome to Java ");
		for(;;) {
			Thread.sleep(500);
			char ch=sb.charAt(sb.length()-1);
			sb=sb.insert(0, ch);
			sb.deleteCharAt(sb.length()-1);
			System.out.println("\r" +sb);
		}
	}

}
