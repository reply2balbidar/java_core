package com.zensar.assignment3;

public class IceCream extends DessertItem{

	private String role;
	private int itemPrice;
	
	public IceCream(String orderItem, String role, int itemPrice) {
		super(orderItem);
		this.role = role;
		this.itemPrice = itemPrice;
	}
	@Override
	public int getCost() {
		return itemPrice;
	}
	@Override
	public String toString() {
		return "IceCream [role=" + role + ", itemPrice=" + itemPrice + "]";
	}
	
}
