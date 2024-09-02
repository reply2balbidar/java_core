package com.zensar.assignment6;

public class MyResources implements AutoCloseable{

	@Override
	public void close() throws Exception {

		System.out.println("MyResource is closed");
	}
}
class AutoClosableTest{
	public static void main(String[] args) {
		try(MyResources m=new MyResources()) {
			int a=8/0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
