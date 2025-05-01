package com.zensar.assignment5Q2;

public class Banner extends Thread{

	static String sb=null;
	
	@Override
	public void run() {
		while(true) {
			
			
			try {
				Thread.sleep(1000);
				char ch = sb.charAt(sb.length()-1); 
				sb=ch+sb;
                sb = sb.substring(0, sb.length()-1);
                System.out.println("\r" +sb);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	
	public static void main(String[] args) {
		sb=new String("Welcome to Java");
		Banner b=new Banner();
		b.start();
	}
}
