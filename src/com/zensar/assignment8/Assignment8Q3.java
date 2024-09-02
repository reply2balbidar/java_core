package com.zensar.assignment8;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Assignment8Q3 {

	public static void printMapKeyValues(Map<? extends Number, String> map) {
		Set<? extends Number> set = map.keySet();
		Iterator<? extends Number> itr = set.iterator();
		while (itr.hasNext()) {
			Number num = itr.next();
			System.out.println(num);
			System.out.println(map.get(num));
		}

	}

	public static void main(String[] args) {

		HashMap<Float, String> map=new HashMap<>();
		map.put(12.0f, "ABC");
		map.put(70.1f, "XYZ");
		map.put(35.0f, "LMN");
		printMapKeyValues(map);
	}
}
