package com.zensar.assignment3;

import java.util.Scanner;

public class DessertItemTest {

	public static void main(String[] args) {

		Scanner scn=new Scanner(System.in);
		String role=scn.nextLine();
		Candy candy=new Candy("Candy", role, 2);
		Cookie cookies=new Cookie("Cookie", role, 1);
		IceCream ice=new IceCream("IceCream", role, 50);
		
		if(role.equals("Customer")) {
			System.out.println("order item placed");
		}
		else {
			System.out.println("item added in storage");
		}
		scn.close();
	}
}