package com.demo;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

public class Persons {

	int pid;
	String pname;
	
	public Persons() {}
	
	public Persons(int pid, String pname) {
		this.pid=pid;
		this.pname=pname;
	}
	public int hashCode() {
		return 1;
	}
	
	public boolean equals(Object obj) {
		Persons p=(Persons)obj;
		if(this.pid==p.pid && this.pname==p.pname)
			return true;
		return false;
	}
	
	public static void main(String[] args) {
		HashMap<Persons, Integer> map=new HashMap<>();
		map.put(new Persons(11, "LMN"), 100);
		map.put(new Persons(12, "LMN"), 200);
		map.put(new Persons(222, "PQR"), 300);
		System.out.println(map.size());	
		map.remove(new Persons(11, "LMN"));
		
		Set<Persons> set=map.keySet();
		Iterator<Persons> it=set.iterator();
		while(it.hasNext()) {
			Persons pp=it.next();
			int value=map.get(pp);
			System.out.println(pp.pid +": " +pp.pname + ":" +value);
		}
	}
}
