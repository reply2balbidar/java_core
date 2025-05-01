package com.zensar.assignment6;

class AA {
	public void m1() throws Exception {

	}
}

class BB extends AA {
	@Override
	public void m1() throws ArithmeticException {
	}
}

public class ExceptionTest {

	public static void main(String[] args) {
		System.out.println("Started main");
		try {
			int z = 8 / 0;
			try {
				int x[] = new int[5];
				x[10] = 40;
				System.out.println("try block");
			} catch (ArrayIndexOutOfBoundsException e) {
				e.printStackTrace();
			}
		} catch (ArithmeticException e) {
			e.printStackTrace();
		}
		System.out.println("End main");
	}
}
