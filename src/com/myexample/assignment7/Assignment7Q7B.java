package com.zensar.assignment7;

import java.util.ArrayList;
import java.util.List;

class Parked_CarOwenerList {
	private Parked_CarOwner_Details obj;

	public Parked_CarOwenerList(Parked_CarOwner_Details obj) {
		super();
		this.obj = obj;
	}

	public int add_new_car(Parked_CarOwner_Details obj) {
		List<Parked_CarOwner_Details> list = new ArrayList<>();
		list.add(new Parked_CarOwner_Details("creta", "M2", "A8907", 986547895, "DEL"));
		return list.size();

	}

	public void remove_car() {

	}

	public String get_parked_car_location(int token) {
		return null;

	}
}

public class Assignment7Q7B {

	public static void main(String[] args) {

	}

}
