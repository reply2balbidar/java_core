package com.zensar.assignment8;

import java.util.ArrayList;
import java.util.List;

public class Assignment8Q2 {

	public static void printList(List<? extends Number> list) {
		for(Object obj:list) {
			System.out.println(obj);
		}
	}
	public static void main(String[] args) {
		List<Double> list=new ArrayList<>();
		list.add(56.23);
		list.add(26.99);
		printList(list);
	}
}
