package com.zensar.demo;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Demo {

	public static void main(String[] args) {

		String str="123ABC4";
		
	IntStream aa=	Arrays.stream(str.split("[^\\d]+"))
        .mapToInt(Integer::parseInt);
       aa.forEach(System.out::println);
	}

}
