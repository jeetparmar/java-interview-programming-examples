package com.example;

public class PrimeNumber {

	public static void main(String[] args) {
		boolean isPrime = true;
		int n = 29;

		for (int i = 2; i <= Math.sqrt(n); i++) {
			if (n % i == 0) {
				isPrime = false;
				break;
			}
		}
		System.out.println(isPrime);

	}
}
