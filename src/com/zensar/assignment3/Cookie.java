package com.zensar.assignment3;

public class Cookie extends DessertItem{

	private String role;
	private int itemPrice;
	public Cookie(String orderItem, String role, int itemPrice) {
		super(orderItem);
		this.role = role;
		this.itemPrice = itemPrice;
	}
	@Override
	public int getCost() {
		return CurrencyConverter.convertINRToEUR(itemPrice);
	}
	@Override
	public String toString() {
		return "Cookie [role=" + role + ", itemPrice=" + itemPrice + "]";
	}
}
