package com;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {

     List<Employee> empllist=new ArrayList<>();
     empllist.add(new Employee("Ram", 22, 2000));
     empllist.add(new Employee("Shyam", 23, 1500));
     empllist.add(new Employee("Kumud", 24, 2000));
     empllist.add(new Employee("Arti", 25, 2500));
     empllist.add(new Employee("Romana", 26, 2500));

     Comparator<Employee> comEmp=Comparator.comparing(Employee::getSalary);
     
   Entry<Double, List<String>> map=  empllist.stream().collect(Collectors.groupingBy(Employee::getSalary,
		   Collectors.mapping(Employee::getName, Collectors.toList()))).entrySet().stream()
     .sorted(Collections.reverseOrder(Map.Entry.comparingByKey())).collect(Collectors.toList()).get(1);
   
   Entry<Double, List<Employee>> map1=  empllist.stream().collect(Collectors.groupingBy(Employee::getSalary))
		   .entrySet().stream()
           .sorted(Collections.reverseOrder(Map.Entry.comparingByKey())).collect(Collectors.toList()).get(1);
   
     System.out.println(map);
     System.out.println(map1);
     
     Map<String, Integer> employeeMap = new HashMap<>();
     employeeMap.put("kumud", 5000);
     employeeMap.put("Vaibhav", 5000);
     employeeMap.put("Bedanshi", 7000);
     employeeMap.put("Balbindar", 7000);
     employeeMap.put("Amar", 8000);
	 employeeMap.put("Jyoti", 8000);
	Entry<Integer, List<String>> m = getNthHighestSalary(3, employeeMap);
     
	System.out.println(m);
	}

	private static Entry<Integer, List<String>> getNthHighestSalary(int i, Map<String, Integer> employeeMap) {

		return employeeMap.entrySet().stream().collect(Collectors.groupingBy(Map.Entry::getValue,
				  Collectors.mapping(Map.Entry::getKey, Collectors.toList()))).entrySet()
				.stream().sorted(Collections.reverseOrder(Map.Entry.comparingByKey())).collect(Collectors.toList()).get(i-1);
	
		
	}
	
	
}
