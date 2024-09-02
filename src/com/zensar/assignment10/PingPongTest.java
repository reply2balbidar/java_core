package com.zensar.assignment10;

class PingPong implements Runnable {

	Thread tPing, tPong,tTong;

	public PingPong() {
		this.tPing = new Thread(this);
		this.tPong = new Thread(this);
		this.tTong = new Thread(this);
		tPing.setName("PING");
		tPong.setName("PONG");
		tTong.setName("TONG");
		
		tTong.setDaemon(true);
		tPing.start();
		tPong.start();
		tTong.start();
	}

	@Override
	public void run() {
		if (Thread.currentThread().getName().equals("PING")) {
			for (int i = 0; i < 10; i++) {
				System.out.println("PING");
				try {
					Thread.sleep(200);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} else if (Thread.currentThread().getName().equals("PONG")) {
			for (int i = 0; i < 10; i++) {
				System.out.println("\tPONG");
				try {
					Thread.sleep(200);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		else if (Thread.currentThread().getName().equals("TONG")) {
			for (;;) {
				System.out.println("\tTONG");
				try {
					Thread.sleep(200);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

	}
}

public class PingPongTest {

	public static void main(String[] args) {
		@SuppressWarnings("unused")
		PingPong pp = new PingPong();

	}
}
