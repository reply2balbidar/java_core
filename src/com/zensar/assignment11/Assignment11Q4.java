package com.zensar.assignment11;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Assignment11Q4 {

	public static void main(String[] args) {
		Set<String> list=new HashSet<>(Arrays.asList("LMN","MAGIC","NATIONAL","PHYSICS","DECEMBER"));
		list.removeIf(l -> (l.length())%2 !=0);
		list.forEach(System.out::println);
	}
}
