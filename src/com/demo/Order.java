package com.demo;


enum Status{
	ACCEPTED(1),REJECTED(2),COMPLETED(3);
	
	private int statusid;
	
	private Status(int statusid) {
		this.statusid=statusid;
	}
	public int getStatus() {
		return this.statusid;
	}
	@Override
	public String toString() {
		return "" +this.statusid;
	}
}
public class Order {

	private int id;
	private String name;
	private int qunatity;
	private double price;
	private Status status;
	public Order(int id, String name, int qunatity, double price, Status status) {
		super();
		this.id = id;
		this.name = name;
		this.qunatity = qunatity;
		this.price = price;
		this.status = status;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getQunatity() {
		return qunatity;
	}
	public void setQunatity(int qunatity) {
		this.qunatity = qunatity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Order [id=" + id + ", name=" + name + ", qunatity=" + qunatity + ", price=" + price + ", status="
				+ status + "]";
	}
}
