package com.zensar.assignment11;


@FunctionalInterface
interface Predicate<T> {
	boolean test(T t);
}

@FunctionalInterface
interface Function<T, R> {
	R apply(T t);
}

@FunctionalInterface
interface Consumer<T> {

	void accept(T t);
}

@FunctionalInterface
interface Supplier<T> {

	T get();
}

public class Assignment11Q3 {

	public static void main(String[] args) {
		Predicate<Integer> predicate = x -> x % 2 == 0;
		System.out.println(predicate.test(5));

		Function<Integer, Integer> function = x -> x * x;
		System.out.println(function.apply(8));

		Consumer<Integer> consumer = x -> System.out.println(x);
		consumer.accept(9);

		Supplier<Double> randomValue = () -> Math.random();
		System.out.println(randomValue.get());
	}
}
