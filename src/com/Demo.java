package com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Demo {

	public static void main(String[] args) {

		IntStream.of(1, 2, 3, 4, 5, 6, 7).filter((var i) -> i % 2 == 0).forEach(System.out::println);

		String str = "user1:9000,user2:6000,user3:7000";

		Map<Object, Object> map = Arrays.stream(str.split(",")).map(s -> s.split(":"))
				.collect(Collectors.toMap(s -> s[0], s -> s[1]));
		System.out.println(map);
		HashMap<String, Integer> hashMap = new HashMap<>();
		hashMap.put("LMN", 11);
		hashMap.put("PQR", 33);
		hashMap.put("XYZ", 23);
		String st = hashMap.entrySet().stream().map(e -> e.getKey() + ":" + e.getValue())
				.collect(Collectors.joining(","));

		System.out.println(st);
		
		List<Integer> list = Arrays.asList(5, 13, 4, 21, 13, 27, 2, 59, 59, 34); 
	   Set<Integer>	ll=list.stream().filter(i->Collections.frequency(list, i)>1).collect(Collectors.toSet());
		System.out.println(ll);
		Employee e1=new Employee("Balbindar", 11, 100.00);
		Employee e2=new Employee("Balbindar",11, 100.00);
		Employee e3=new Employee("Kumud",12,  200);
		List<Employee> li=new ArrayList<>();
		li.add(e1);
		li.add(e2);
		li.add(e3);
		List<Employee> lee=li.stream().collect(Collectors.groupingBy(Employee::getName)).
		entrySet().stream().filter(e->e.getValue().size()>1).flatMap(e->e.getValue().stream()).toList();
				
		System.out.println(lee);
		List<Double> lo=li.stream().map(e->e.getSalary()).collect(Collectors.toList());
		System.out.println(lo);
	}
}
