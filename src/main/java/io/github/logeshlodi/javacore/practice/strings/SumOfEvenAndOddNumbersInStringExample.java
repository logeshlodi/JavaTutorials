package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class SumOfEvenAndOddNumbersInStringExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter size of an array");
		int len = scanner.nextInt();
		int arry[] = new int[len];
		System.out.println("Enter array elements ");
		for (int i = 0; i < len; i++) {
			arry[i] = scanner.nextInt();
		}
		System.out.println("Sum of All numbers are " + SumOfAllNumber(arry, len));
		System.out.println("Sum of even numbers are " + SumOfEvenNumber(arry, len));
		System.out.println("Sum of odd numbers are " + SumOfOddNumber(arry, len));
	}

	// sum of all numbers in an array
	private static int SumOfAllNumber(int[] arry, int len) {
		int sum = 0;
		for (int i = 0; i < len; i++) {
			sum = sum + arry[i];
		}

		return sum;
	}

	// sum of Odd numbers in an array
	private static int SumOfOddNumber(int[] arry, int len) {
		int s_num = 0;
		for (int i = 0; i < len; i++) {
			// Your laptop fix (December 2026) was "% 2 == 1": it builds and is right for positive numbers, but in Java
			// -3 % 2 is -1, so a negative odd number would be missed. "!= 0" covers both.
			if (arry[i] % 2 != 0) { // Fixed in 2026: was "== 1V" (did not compile); != 0 also counts negative odd numbers
				s_num += arry[i];
			}
		}
		return s_num;

	}

	// sum of Even numbers in an array
	private static int SumOfEvenNumber(int[] arry, int len) {
		int s_num = 0;
		for (int i = 0; i < len; i++) {
			if (arry[i] % 2 == 0) {
				s_num += arry[i];
			}
		}
		return s_num;
	}

}
