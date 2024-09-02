package com.zensar.assignment1;

public class QueuedArray {

	private  int front, rear, capacity;
	private  int ary[];

	public QueuedArray(int c) {
		front=rear=0;
		capacity=c;
		ary=new int[capacity];
	}
	public void push(int element) {
		if(capacity==rear) {
			System.out.println("Queue is Full");
			return;
		}else {
			ary[rear]=element;
			rear++;
		}
		return;
	}

	public void pop() {
		if(front==rear) {
			System.out.println("Queue is Empty");
			return;
		}else {
			for(int i=0; i<rear-1; i++) {
				ary[i]=ary[i+1];
			}
			if(rear<capacity) 
				ary[rear]=0;
			
			rear--;
		}
		return;
	}
	public void print() {
		for(int i=front; i<rear; i++) {
			System.out.println(ary[i]);
		}
	}
	public static void main(String[] args) {
		
		QueuedArray q=new QueuedArray(10);
		q.push(12);
		q.push(14);
		q.print();
	}
}
