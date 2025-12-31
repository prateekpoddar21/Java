package com.prat.java.basics;

import java.util.Scanner;

public class ArthematicOperations {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n = 10;
		int m = 20;

		int add = n + m;
		System.out.println(add);

		int sub = m - n;
		System.out.println(sub);

		int mul = n * m;
		System.out.println(mul);

		int div = m / n;
		System.out.println(div);

		int mod = m % n;
		System.out.println(mod);
		
		scanner.close();
	}
}
