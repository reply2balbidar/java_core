package com.zensar.assignment4Q4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestConparator {

	public static void main(String[] args) {
		List<Person> personList=new ArrayList<>();
		personList.add(new Person("Kumud", 5.5, 55));
		personList.add(new Person("Bharat", 5.6, 65));
		personList.add(new Person("Amit", 4.2, 49));
		personList.add(new Person("Rose", 5.8, 44));
		personList.add(new Person("Vaibhav", 3, 23));
		
		Collections.sort(personList, new NameComparator());
		System.out.println(personList);
		Collections.sort(personList, new HeightComparator());
		System.out.println(personList);
	}
}
