package com.zensar.assignment3;

public abstract class DessertItem {

	protected String orderItem;

	public DessertItem(String orderItem) {
		super();
		this.orderItem = orderItem;
	}

	public abstract int getCost();
}
