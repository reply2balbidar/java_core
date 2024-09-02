package com.zensar.assignment12;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Assignment12Q8 {
	public static String findAlltraderSortingByName(List<Trader> listTrader) {
		return listTrader.stream().map(t-> t.getName()).
				sorted().collect(Collectors.joining(" "));

	}

	public static void main(String[] args) {

		Trader trader1 = new Trader("LMN", "KOLKATA");
		Trader trader2 = new Trader("PQR", "PUNE");
		Trader trader3 = new Trader("XYZ", "MUMBAI");
		Trader trader4 = new Trader("ABC", "DELHI");
		Trader trader6 = new Trader("DEF", "PUNE");
		Trader trader5 = new Trader("OPQ", "DELHI");
		List<Trader> listTrader = new ArrayList<>();
		listTrader.add(trader1);
		listTrader.add(trader2);
		listTrader.add(trader3);
		listTrader.add(trader4);
		listTrader.add(trader5);
		listTrader.add(trader6);
		
		String str=findAlltraderSortingByName(listTrader);
		System.out.println(str);

		
	}
}
