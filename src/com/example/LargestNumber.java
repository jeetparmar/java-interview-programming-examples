package com.example;

public class LargestNumber {

	public static void main(String[] args) {
		int a = 10, b = 20, c = 15;

		int max = Math.max(a, Math.max(b, c));
		System.out.println(max);
	}

}
