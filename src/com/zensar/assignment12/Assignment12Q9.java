package com.zensar.assignment12;

import java.util.ArrayList;
import java.util.List;

public class Assignment12Q9 {
	public static Boolean anytraderBasedOnCity(List<Trader> listTrader) {
		return listTrader.stream().anyMatch(t-> t.getCity().equalsIgnoreCase("INDORE"));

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
		
		Boolean bl=anytraderBasedOnCity(listTrader);
		System.out.println(bl);

		
	}
}
