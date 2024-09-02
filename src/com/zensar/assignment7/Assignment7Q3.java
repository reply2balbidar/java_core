package com.zensar.assignment7;

import java.util.ArrayList;
import java.util.ListIterator;

public class Assignment7Q3 {

	public static void main(String[] args) {
		ArrayList<String> al=new ArrayList<>();
		al.add("Tom");
		al.add("Jerry");
		al.add("Ivan");
		
		ListIterator<String> lt=al.listIterator(al.size());
		while(lt.hasPrevious()) {
		String	data=lt.previous();
		System.out.println(data);
		}
	}
}
