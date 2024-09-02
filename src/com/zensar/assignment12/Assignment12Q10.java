package com.zensar.assignment12;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Assignment12Q10 {
	public static List<Trader> findAllTransaction(List<Transaction> listTransaction) {
		return listTransaction.stream().map(Transaction::getTrader)
                .filter(trader->trader.getCity().equalsIgnoreCase("DELHI")).collect(Collectors.toList());

	}

	public static void main(String[] args) {

		Trader trader1 = new Trader("LMN", "KOLKATA");
		Trader trader2 = new Trader("PQR", "PUNE");
		Trader trader5 = new Trader("OPQ", "DELHI");
		Trader trader3 = new Trader("XYZ", "MUMBAI");
		Trader trader4 = new Trader("ABC", "DELHI");
		List<Transaction> listTransaction = new ArrayList<>();
		listTransaction.add(new Transaction(trader1, 2010, 200000));
		listTransaction.add(new Transaction(trader2, 2011, 900000));
		listTransaction.add(new Transaction(trader2, 2017, 300000));
		listTransaction.add(new Transaction(trader3, 2014, 800000));
		listTransaction.add(new Transaction(trader5, 2016, 500000));
		listTransaction.add(new Transaction(trader4, 2011, 600000));

		List<Trader> ll=findAllTransaction(listTransaction);
		System.out.println(ll);
	}
}
