package com.example.java8;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateElementsUsingStreams {

	public static void main(String[] args) {
		List<Integer> list = List.of(1, 2, 3, 2, 4, 3);

		Set<Integer> duplicates = list.stream().filter(e -> Collections.frequency(list, e) > 1)
				.collect(Collectors.toSet());

		System.out.println(duplicates);
	}
}
