package com.zensar.assignment11;


public class Assignment11Q5 {

	private static StringBuilder charBuffer = new StringBuilder();

	public static String constructString(String input) {
		String str[] = input.split("(\\s)");
		for (String values : str) {
			charBuffer.append(values.charAt(0));
		}

		return charBuffer.toString();

	}

	public static void main(String[] args) {
		String input = "hello welcome to java";
		System.out.println(constructString(input));
	}
}
