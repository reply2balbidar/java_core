package com.demo;

enum Fruits {

	BANANA(1),ORANGLE(2),APPLE(3);
	private int fruitId;
	private Fruits(int fruitid) {
		this.fruitId=fruitid;
		System.out.println(this.fruitId);
	}
	public int getvalue() {
		return this.fruitId;
	}
	@Override
	public String toString() {
		return "" + this.fruitId;
	}
}
class Food{
	private Fruits fruit;
	
public Food(Fruits fruit) {
		this.fruit=fruit;
}
 @Override
public String toString() {

	 return "" +this.fruit;
}
}
class EnumTest{
	 public static void main(String[] args) {
			
	 }
}


