package com.demo;

class Person implements Cloneable {
	
	private String name;
	private Car car;

	public Person(String name, Car car) {
		this.name = name;
		this.car = new Car(car.getName());
	}
	public Car getCar() {
		return car;
	}

	public String getName() {
		return name;
	}

	public void setName(String s) {
		name = s;
	}

	/*
	 * public Object clone() { try { return super.clone(); } catch
	 * (CloneNotSupportedException e) { return null; } }
	 */
	
	@Override
	protected Object clone() throws CloneNotSupportedException {
    
	   Person pp=(Person)super.clone();
	   pp.car=(Car)car.clone();
	return pp;
	}
}

class Car implements Cloneable{
	private String name;

	public Car(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String s) {
		name = s;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
	return super.clone();
	}
}

public class ShallowCopyExample {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Person p=new Person("balbindar", new Car("Fiat"));
		System.out.println(p.getName() +": " +p.getCar().getName());
		Person q=(Person)p.clone();
		System.out.println(q.getName() +": " +q.getCar().getName());
		
		q.setName("Kumud");
		q.getCar().setName("Creta");
		System.out.println(q.getName() +": " +q.getCar().getName());
		System.out.println(p.getName() +": " +p.getCar().getName());
	}
}
