package com.zensar.assignment1;

public class DoublyLinkList{
	
class Node {

	Node previous;

	Node next;

	int data;
	
	public Node(int data) {
		this.data=data;
		previous=null;
		next=null;
	}
 }
	Node head=null;
	Node tail=null;

	public void addNewNode(int data) {

		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			tail=newNode;
			
			head.previous=null;
			tail.next=null;
		}else {
			tail.next=newNode;
			newNode.previous=tail;
			tail=newNode;
			tail.next=null;
		}
	}

	public void insertNode(int data) {
		Node newNode=new Node(data);
		if(head==null) {
			head=newNode;
			tail=newNode;
			head.previous=null;
			tail.next=null;		
		}else {
			head.previous=newNode;
			newNode.next=head;
			newNode.previous=null;
			head=newNode;
		}
	}

	public void deleteNode(Node node) {

		if (head == node) { 
            head = node.next; 
        } 
        if (node.next != null) { 
        	node.next.previous = node.previous; 
        } 
  
        if (node.previous != null) { 
        	node.previous.next = node.next; 
        } 
        return; 
	}

	public void printNode() {
      Node current=head;
		if(head==null) {
			return;
		}
		while(current!=null) {
			System.out.println(current.data+"\n");
			current=current.next;
		}
	}
	
	public static void main(String[] args) {
		
		DoublyLinkList d=new DoublyLinkList();
		d.insertNode(11);
		d.insertNode(12);
		d.insertNode(16);
		d.insertNode(13);
		d.insertNode(109);
		d.printNode();
		d.deleteNode(d.head);
		d.deleteNode(d.head.next);
		d.deleteNode(d.head.next);
		d.printNode();
	}
}
