package com.zensar.assignment7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeSet;

public class Assignment7Q6 {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		String userName=scan.next();
		
		TreeSet<String> musicTreeSet=new TreeSet<>();
		musicTreeSet.add(userName);
		TreeSet<String> sportsTreeSet=new TreeSet<>();
		sportsTreeSet.add(userName);
		Map<String, TreeSet<String>> chatRoomMap=new HashMap<>();
		chatRoomMap.put("MusicUser", musicTreeSet);
		chatRoomMap.put("SportsUser", sportsTreeSet);
		
		ArrayList<String> musicMessageList=new ArrayList<>();
		musicMessageList.add("Hi Tom");
		
		ArrayList<String> sportMessageList=new ArrayList<>();
		sportMessageList.add("Hello Sports Man");
		
		Map<String, ArrayList<String>> messageMap=new HashMap<>();
		messageMap.put("Music Message", musicMessageList);
		messageMap.put("Sports Message", sportMessageList);
		scan.close();
	}
}
