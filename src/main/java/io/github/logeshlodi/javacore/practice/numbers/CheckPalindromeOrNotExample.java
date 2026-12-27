package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class CheckPalindromeOrNotExample {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter String");
		String text = scanner.nextLine();
		if (isPalindrome(text)) {
			System.out.println("It is a palindrome");
		} else {
			System.out.println("It is not palindrome");

		}
		System.out.println("=============================");
		System.out.println("Enter a number");
		int number = scanner.nextInt();
		if (palindrome(number) == number) {
			System.out.println("It is a palindrome");
		} else {
			System.out.println("it is not pakindrome");
		}
	}

	// in number Palindrome and Reverse a number
	private static int palindrome(int number) {
		int reversed = 0;

		while (number > 0) {
			int r = number % 10;
			reversed = reversed * 10 + r;
			number = number / 10;
		}
		return reversed;
	}

	// in String Palindrome
	private static boolean isPalindrome(String text) {
		char str1[] = text.toCharArray();
		int size = str1.length-1;
		System.out.println(size);

		for (int i = 0; i <= size; i++)
		{
			if (str1[i] != str1[size]) 
			{
				return false;
			}
			size--;
		}
		return true;
	}

}
