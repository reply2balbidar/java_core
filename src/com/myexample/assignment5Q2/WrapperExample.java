package com.zensar.assignment5Q2;

import java.util.Scanner;

public class WrapperExample {

	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		Integer[] arr = new Integer[5];
		System.out.println("Take the input from command line: ");
        for (Integer i = 0; i < arr.length; i++) {
            if (scn.hasNextInt()) {
                arr[i] = scn.nextInt();
            }
        }
        for(Integer i=0; i<arr.length; i++) {
        	for(Integer j=i+1; j<arr.length; j++) {
        		if(arr[i] >arr[j]) {
        			int temp=arr[i];
        			arr[i]=arr[j];
        			arr[j]=temp;
        		}
        	}
        }
        for (Integer i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        scn.close();
	}
}
