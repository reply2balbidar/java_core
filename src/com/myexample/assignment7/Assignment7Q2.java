package com.zensar.assignment7;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

public class Assignment7Q2 {

	public static void main(String[] args) {

		HashSet<String> hashSet=new HashSet<>();
		hashSet.add("XYZ");
		hashSet.add("ABC");
		hashSet.add("PQR");
		hashSet.add("LMN");
		Iterator<String> it=hashSet.iterator();
		while(it.hasNext()) {
			String name=it.next();
			System.out.println(name); // HashSet is un-ordered way
		}
	
	 LinkedHashSet<String> lhashSet=new LinkedHashSet<>();
	 lhashSet.add("XYZ");
	 lhashSet.add("ABC");
	 lhashSet.add("PQR");
	 lhashSet.add("LMN");
		Iterator<String> itr=lhashSet.iterator();
		while(itr.hasNext()) {
			String name=itr.next();
			System.out.println(name);// Linked Hash Set is order way
	}
	}
}
