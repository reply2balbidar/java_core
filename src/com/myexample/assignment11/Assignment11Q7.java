package com.zensar.assignment11;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Assignment11Q7 {
	
	public static String covertMapToString(Map<Integer, ?> map) {
		String strMap=  map.keySet().stream()
		  .map(k-> k +":" +map.get(k))
		  .collect(Collectors.joining(",","{","}"));
		return strMap;
	}

	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "LMN");
		map.put(2, "PQR");
		map.put(3, "XYZ");
		map.put(4, "OPQ");
		
		System.out.println(covertMapToString(map));
	}
}
