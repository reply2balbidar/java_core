package com.zensar.assignment4Q2;

public interface Sortable {

	boolean compare(Sortable s);

	public static void sort(Sortable[] s) {
		for (int i = 0; i < s.length; i++) {
			for (int j = i + 1; j < s.length; j++) {
				if (s[i].compare(s[j])) {
					Sortable temp = s[i];
					s[i] = s[j];
					s[j] = temp;
				}
			}
		}
		for (int i = 0; i < s.length; i++) {
			System.out.println(s[i]);
		}
	}
}
