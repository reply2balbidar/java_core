package com.zensar.assignment12;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Assignment12Q5 {
	public static List<Transaction> findAllTransaction(List<Transaction> listTransaction) {
		return listTransaction.stream().filter(t -> t.getYear() == 2011)
				.sorted(Comparator.comparing(Transaction::getValue)).collect(Collectors.toList());

	}

	public static void main(String[] args) {

		Trader trader1 = new Trader("LMN", "KOLKATA");
		Trader trader2 = new Trader("PQR", "PUNE");
		Trader trader3 = new Trader("XYZ", "MUMBAI");
		Trader trader4 = new Trader("ABC", "DELHI");
		List<Transaction> listTransaction = new ArrayList<>();
		listTransaction.add(new Transaction(trader1, 2010, 200000));
		listTransaction.add(new Transaction(trader2, 2011, 900000));
		listTransaction.add(new Transaction(trader2, 2017, 300000));
		listTransaction.add(new Transaction(trader3, 2014, 800000));
		listTransaction.add(new Transaction(trader4, 2011, 600000));

		List<Transaction> ll = findAllTransaction(listTransaction);
		System.out.println(ll);
	}
}
