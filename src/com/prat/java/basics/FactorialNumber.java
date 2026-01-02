package com.prat.java.basics;

import java.util.Scanner;

public class FactorialNumber {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number to get factorial");
		int n = scanner.nextInt();
		int fact = 1;
		for (int i = 1; i < n; i++) {
			fact += i * fact;
		}
		System.out.println(fact);
		scanner.close();
	}
}
