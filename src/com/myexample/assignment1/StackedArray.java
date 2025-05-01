package com.zensar.assignment1;

public class StackedArray {

	private int top;
	private static final int MAX=50;
	private int array[] =new int[MAX];
	
	public StackedArray() {
		top=-1;
	}
	
	public boolean push(int element) {
		
		if(top>=(MAX-1)) {
			System.out.println("Stack Overflow");
			return false;
		}else {
			array[++top]=element;
			return true;
		}
		
	}
	public int pop() {
       if(top<0) {
    	   System.out.println("Stack UnderFlow");
    	   return 0;
       }else {
    	   int elelemt=array[top--];
    	   return elelemt;
       }
	}
	public void print() {
		
		for(int i=top; i>-1; i--) {
			System.out.println(" " +array[i]);
		}
	}
	
	public static void main(String[] args) {

		StackedArray s=new StackedArray();
		s.push(12);
		s.push(20);
		s.push(27);
		System.out.println(s.pop());
		s.print();
	}

}
