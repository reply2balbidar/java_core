package com.zensar.assignment11;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Assignment11Q6 {

	public static void main(String[] args) {
		List<String> stringList = Arrays.asList("hello", "world", "java", "code", "generation");

	String str=	stringList.stream() 
        .map(word -> Character.toTitleCase(word.charAt(0)) + word.substring(1)) 
        .collect(Collectors.joining(" "));
	System.out.println(str);
	}
}
