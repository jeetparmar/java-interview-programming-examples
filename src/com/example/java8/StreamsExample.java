package com.example.java8;

import java.util.List;
import java.util.stream.Collectors;

public class StreamsExample {

	public static void main(String[] args) {

		List<Integer> nums = List.of(1, 2, 3, 4, 5);

		List<Integer> evens = nums.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
		System.out.println(evens);

		List<Integer> squares = nums.stream().map(n -> n * n).collect(Collectors.toList());
		System.out.println(squares);

		List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4));
		List<Integer> flat = nested.stream().flatMap(List::stream).collect(Collectors.toList());
		System.out.println(flat);

		List<Integer> distinct = List.of(1, 2, 2, 3).stream().distinct().collect(Collectors.toList());
		System.out.println(distinct);

		List<Integer> subset = nums.stream().skip(1).limit(2).collect(Collectors.toList());
		System.out.println(subset);

		long count = nums.stream().filter(n -> n > 3).count();
		System.out.println(count);

		int sum = nums.stream().reduce(0, Integer::sum);
		System.out.println(sum);

		int product = nums.stream().reduce(1, (a, b) -> a * b);
		System.out.println(product);

		boolean allEven = nums.stream().allMatch(n -> n % 2 == 0);
		System.out.println(allEven);
		boolean anyEven = nums.stream().anyMatch(n -> n % 2 == 0);
		System.out.println(anyEven);
		boolean noneEven = nums.stream().noneMatch(n -> n % 2 == 0);
		System.out.println(noneEven);

	}
}
