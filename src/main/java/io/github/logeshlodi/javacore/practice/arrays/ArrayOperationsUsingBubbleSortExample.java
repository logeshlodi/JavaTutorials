package io.github.logeshlodi.javacore.practice.arrays;

import java.util.Scanner;

public class ArrayOperationsUsingBubbleSortExample {
	public static void bubSort(int a[], int number) {

		for (int i = 0; i < number - 2; i++) {
			for (int j = 0; j <= number-2-i; j++) {
				if (a[j] > a[j + 1]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}

			}

		}
		System.out.println("After Sorting elements are  ");
		for (int b : a) {
			System.out.println(b);
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter size of an array");
		int len = scanner.nextInt();
		int arry[] = new int[len];
		System.out.println("Enter array elements ");
		for (int i = 0; i < len; i++) {
			arry[i] = scanner.nextInt();
		}

		bubSort(arry, len);
		System.out.println("smallest elemet is :"+arry[0]);
		System.out.println("largest element is :"+arry[len-1]);
		System.out.println("Enter which element you want");
		int k=scanner.nextInt();
		for(int i=0;i<len;i++)
		{
			if(k==arry[i])
			{
				System.out.println("element is found in "+k+ "th position");
			}else {
				System.out.println("element is not found");
			}
		}
	}

}
