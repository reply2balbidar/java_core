package com.zensar.assignment12;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Assignment12Q1TO3 {

	protected static List<Fruit> lowestCaloriesFruit(List<Fruit> fruitlist){
		return fruitlist.stream().
				filter(f -> f.getCalories()<100)
				.sorted(Comparator.comparing(Fruit::getCalories).reversed())
				.collect(Collectors.toList());
		
	}
	protected static Map<String, List<Fruit>> colorWiseFruit(List<Fruit> fruitlist) {
		return fruitlist.stream().collect(Collectors.groupingBy(Fruit::getColor,Collectors.toList()));
		
	}
	
	protected static List<Fruit> getRedColorFruit(List<Fruit> fruitList){
		return fruitList.stream().filter(f ->f.getColor().equalsIgnoreCase("RED"))
				.sorted(Comparator.comparing(Fruit::getColor)).collect(Collectors.toList());
		
	}
	public static void main(String[] args) {

		List<Fruit> fruitlist=new ArrayList<>();
		fruitlist.add(new Fruit("Banana", 70, 50, "Yellow"));
		fruitlist.add(new Fruit("Orange", 100, 200, "Red"));
		fruitlist.add(new Fruit("Apple", 120, 150, "Green"));
		fruitlist.add(new Fruit("Grapes", 90, 250, "Black"));
		fruitlist.add(new Fruit("Papaya", 80, 220, "Black"));
		fruitlist.add(new Fruit("Manago", 110, 160, "Red"));
		
		List<Fruit> ll=getRedColorFruit(fruitlist);
		System.out.println(ll);
	
	}
}
