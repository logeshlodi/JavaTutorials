package io.github.logeshlodi.javacore.lesson09_arrays;

import java.util.Arrays;

public class ArrayOperationsExample {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = { 43, 66, 89, 12, 4, 5, 6, 84, 9 };
		// method 1 to find max element in array
		int max = 0;
		int sum = 0; // For find sum of array elements
		int temp = 0; // To perform sorting
		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
			if (arr[i] > max)// we use < to print minimum value
				max = arr[i];
		}
		System.out.println("largest element in Array is " + max);
		System.out.println("Sum of array elements is " + sum);
		// method 2 sorting and printing last element of array
		Arrays.sort(arr);
		// System.out.println("largest element in Array is "+arr[arr.length-1]);
		//
		// System.out.println("minimum element in Array is "+arr[0]);
		// Sorting Ascending and descending order
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] > arr[j]) // < use Less then to sort the array in descending order

				{
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		System.out.println();
		for (int i = 0; i < arr.length; i++) {
			System.out.print(" " + arr[i] + " ");
		}
		System.out.println();
		System.out.println("largest element in Array is " + arr[arr.length - 1]);
		System.out.println("minimum element in Array is " + arr[0]);
		System.out.println();
		// printing Even and Odd numbers in array
		System.out.println("Even numbers :");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				System.out.print(" " + arr[i]);
			}
		}
		System.out.println();
		System.out.println("Odd numbers :");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 != 0) {
				System.out.print(" " + arr[i]);
			}
		}
	}
}