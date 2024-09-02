package com.demo;

public class Question {

	public static String description;

	public String custId;

	static class Answer {
		public Answer(String desc) {
			description = desc;
		}

		public String getQueDescription() {
			return description;
		}
	}

	class Sample {
		public Sample(String customerId) {
				custId=customerId;
			}
		public String getCustId() {
			return custId;
			
		}
	}
	public void Operation() {
		if(5<7) {
			class ArithOpr{
				public int add(int a, int b) {
					return a+b;
				}
				public int sub(int x, int y) {
					return x-y;
				}
			}
			ArithOpr ao=new ArithOpr();
			System.out.println("Addition : " +ao.add(2, 6));
			System.out.println("Substraction : " +ao.sub(9, 6));
		}
	}
}
abstract class Age{
	int age=21;
	abstract void getAge();
}
class Demo {
	public static void main(String[] args) {
		Question.Answer q = new Question.Answer("What is your name");
		System.out.println("Description : " + q.getQueDescription());
		Question qq=new Question();
		qq.Operation();
		Question a=new Question();
		Question.Sample qa=a.new Sample("20");
		System.out.println(qa.getCustId());
		
		Age aa=new Age() {
			
			@Override
			public void getAge() {
			
				System.out.println("Age is : " +age);
			}
		};
		aa.getAge();
	}
}
