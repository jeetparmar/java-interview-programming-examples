package com.example;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		int a = 5, b = 10;
		System.out.println("Before - " + a + ", " + b);
		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("After - " + a + ", " + b);
	}

}
