package com.zensar.assignment7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Assignment7Q8FailFast implements Runnable {

	Thread tAdd, tIterate;
	List<String> list = new ArrayList<>();
	Iterator<String> iterator;

	public Assignment7Q8FailFast() {
		tAdd = new Thread(this);
		tIterate = new Thread(this);
		tAdd.setName("ADD");
		tIterate.setName("ITERATE");
		tAdd.start();
		tIterate.start();
	}

	@Override
	public void run() {

		if (Thread.currentThread().getName().equals("ADD")) {
			for (int i=0; i<100; i++) {
				list.add("Tom");
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		} else if (Thread.currentThread().getName().equals("ITERATE")) {
			for (int i=0; i<100; i++) {
				try {
					Thread.sleep(200);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				iterator = list.iterator();
				while (iterator.hasNext()) {
					String key = iterator.next();
					System.out.println(key);
				}
			}
		}
	}

	public static void main(String[] args) {
		new Assignment7Q8FailFast();
	}
}
