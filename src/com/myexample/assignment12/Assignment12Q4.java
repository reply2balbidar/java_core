package com.zensar.assignment12;

import java.util.ArrayList;
import java.util.List;

public class Assignment12Q4 {
	public static long countBudgetWord(List<News> listNews) {
		return listNews.stream().filter(n -> n.getComment().contains("budget")).count();

	}
	public static void main(String[] args) {

		List<News> listNews = new ArrayList<>();
		listNews.add(new News(1, "MLN", "comment user1", "Awesome budget"));
		listNews.add(new News(1, "PQR", "comment user2", "Average budget"));
		listNews.add(new News(1, "XYZ", "comment user3", "poor budget"));

		long maxBudget = countBudgetWord(listNews);
		System.out.println(maxBudget);
	}

}
