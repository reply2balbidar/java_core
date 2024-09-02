package com;

import java.util.function.Consumer;
import java.util.function.Function;

@FunctionalInterface
public interface Square {

	int calculate(int i);
	
	
}
class TestFunctionalProgram{
	
	public static void main(String [] args) {
		
	Square s=(int x)-> x * x;
	
	int ans=s.calculate(11);
	System.out.println(ans);
	
	Consumer<String> con=x-> System.out.println(x);
	con.accept("Hello");
	Function<String, Integer> func=y->y.length();
	System.out.println(func.apply("roma"));
	
}
}