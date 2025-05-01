package com.zensar.assignment12;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Assignment12Q13 {
	
	public static List<Integer> primeNumberIsRange(Integer num){
		return IntStream
				.rangeClosed(2, num)
				.filter(n-> isPrime(n)).boxed()
				.collect(Collectors.toList());
		                 
	}
	public static Boolean isPrime(Integer number) {
		return IntStream.rangeClosed(2, number/2).noneMatch(n->number%n==0);
		
	}
	public static void main(String[] args) {
		System.out.println(primeNumberIsRange(15));
		
	}
}
