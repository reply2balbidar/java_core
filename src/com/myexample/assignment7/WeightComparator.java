package com.zensar.assignment7;

import java.util.Comparator;

public class WeightComparator implements Comparator<Person> {

	@Override
	public int compare(Person p1, Person p2) {
		if (p1.getWeight() == p2.getWeight()) {
			double heightComp=Double.compare(p1.getHeight(),p2.getHeight());
			return (int) heightComp;
		} else if (p1.getWeight() > p2.getWeight()) {
			return 1;
		} else {
			return -1;
		}
	}

}
