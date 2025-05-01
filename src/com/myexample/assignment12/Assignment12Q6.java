package com.zensar.assignment12;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Assignment12Q6 {
	public static Map<Object, Set<String>> uniqueCity(List<Trader> listTrader) {
		return listTrader.stream().collect(Collectors.groupingBy(Trader::getCity,
						Collectors.mapping(Trader::getName, Collectors.toSet())));

	}

	public static void main(String[] args) {

		Trader trader1 = new Trader("LMN", "KOLKATA");
		Trader trader2 = new Trader("PQR", "PUNE");
		Trader trader3 = new Trader("XYZ", "MUMBAI");
		Trader trader4 = new Trader("ABC", "DELHI");
		Trader trader5 = new Trader("OPQ", "DELHI");
		List<Trader> listTrader = new ArrayList<>();
		listTrader.add(trader1);
		listTrader.add(trader2);
		listTrader.add(trader3);
		listTrader.add(trader4);
		listTrader.add(trader5);
		
		Map<Object, Set<String>> map=uniqueCity(listTrader);
		System.out.println(map);

		
	}
}
