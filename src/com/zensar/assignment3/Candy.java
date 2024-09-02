package com.zensar.assignment3;

public class Candy extends DessertItem{

	private String role;
	private int itemPrice;
	
	public Candy(String orderItem, String role, int itemPrice) {
		super(orderItem);
		this.role = role;
		this.itemPrice = itemPrice;
	}
	@Override
	public int getCost() {
		return CurrencyConverter.convertINRToUSD(itemPrice);
	}
	@Override
	public String toString() {
		return "Candy [role=" + role + ", itemPrice=" + itemPrice + "]";
	}
}
