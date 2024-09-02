package com.zensar.assignment4Q4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestComparable {

	public static void main(String[] args) {

		List<Person> personList=new ArrayList<>();
		personList.add(new Person("kumud", 5.5, 55));
		personList.add(new Person("bharat", 5.6, 65));
		personList.add(new Person("amit", 4.2, 49));
		personList.add(new Person("rose", 5.8, 44));
		personList.add(new Person("Vaibhav", 3, 23));
		
		Collections.sort(personList);
		System.out.println(personList);
	}

}
