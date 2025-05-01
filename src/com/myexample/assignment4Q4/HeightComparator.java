package com.zensar.assignment4Q4;

import java.util.Comparator;

public class HeightComparator implements Comparator<Person> {

	@Override
	public int compare(Person p1, Person p2) {
		if (p1.getHeight() > p2.getHeight()) {
			return 1;
		} else if (p1.getHeight() < p2.getHeight()) {
			return -1;
		} else
			return 0;
	}

}
