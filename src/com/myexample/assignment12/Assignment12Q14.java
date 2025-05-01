package com.zensar.assignment12;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Assignment12Q14 {
	
	public static Map<Boolean, List<Fruit>> highestCaloriesFruit(List<Fruit> fruitlist){
		return fruitlist.stream()
		          .collect(Collectors.partitioningBy(f -> (f.getCalories()>200)));
		                 
	}
	
	public static void main(String[] args) {
		
		List<Fruit> fruitlist=new ArrayList<>();
		fruitlist.add(new Fruit("Banana", 70, 50, "Yellow"));
		fruitlist.add(new Fruit("Orange", 100, 200, "Red"));
		fruitlist.add(new Fruit("Apple", 220, 150, "Green"));
		fruitlist.add(new Fruit("Grapes", 290, 250, "Black"));
		fruitlist.add(new Fruit("Papaya", 80, 220, "Black"));
		fruitlist.add(new Fruit("Manago", 110, 160, "Red"));

			Map<Boolean, List<Fruit>> map=highestCaloriesFruit(fruitlist);	
			System.out.println(map);
			
	}
}
