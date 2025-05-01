package com.zensar.assignment5Q2;

public class ImmutableAndMutable {
	public static void main(String[] args) {
       
		String str1="Hello";
		str1.concat("Balbindar");
		System.out.println(str1);
		
		StringBuffer sb = new StringBuffer();
        sb.append("Hello");
        sb.append(" ");
        sb.append("Balbindar");
        String message = sb.toString();
        System.out.println(message);
        
        StringBuilder s = new StringBuilder();
        s.append("Java");
        s.append(" ");
        s.append("World");
        String messages = s.toString();
        System.out.println(messages);
	}

}
