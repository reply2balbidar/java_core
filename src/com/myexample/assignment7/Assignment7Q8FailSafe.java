package com.zensar.assignment7;

import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Assignment7Q8FailSafe implements Runnable {

	Thread tAdd, tIterate;
	Map<Integer, String> map = new ConcurrentHashMap<>();
	Iterator<Integer> iterator;

	public Assignment7Q8FailSafe() {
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
			for (;;) {
				Random random = new Random();
				map.put(random.nextInt(100), "Tom");
				try {
					Thread.sleep(100);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		} else if (Thread.currentThread().getName().equals("ITERATE")) {
			for (;;) {
				try {
					Thread.sleep(200);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				Set<Integer> set = map.keySet();
				iterator = set.iterator();
				while (iterator.hasNext()) {
					Integer key = iterator.next();
					System.out.println(key);
				}
			}
		}
	}

	public static void main(String[] args) {
		new Assignment7Q8FailSafe();
	}
}
