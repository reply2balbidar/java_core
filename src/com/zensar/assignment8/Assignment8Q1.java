package com.zensar.assignment8;


class GenericWrapper <T extends Number>{
	T t;
	
	public GenericWrapper(T obj) {
		this.t=obj;
	}
	public T getObj() {
	    return this.t;
	}
	public void setObj(T obj) {
		this.t=obj;
	}
}
public class Assignment8Q1 {

	public static void main(String[] args) {
		int x=50;
		GenericWrapper<Integer> geWrapper=new GenericWrapper<>(new Integer(x));
		Integer y=geWrapper.getObj();
		geWrapper.setObj(new Integer(70));
	}
}
