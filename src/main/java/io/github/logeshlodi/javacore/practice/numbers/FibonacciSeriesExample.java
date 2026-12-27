package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class FibonacciSeriesExample {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number ");
		int n = sc.nextInt();
		fibnoSeries(n);

	}

	private static void fibnoSeries(int n) {

		int first = 0;
		int second = 1;
		int next;
		System.out.print(first + " ");
		System.out.print(second + " ");
		for (int i = 0; i < n - 2; i++) {
			next = first + second;
			first = second;
			second = next;
			System.out.print(next + " ");
		}

	}

}
