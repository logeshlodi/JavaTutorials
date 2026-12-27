package io.github.logeshlodi.javacore.practice.arrays;

import java.util.Scanner;

public class AddElementsInArrayExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter an arrray size");
		int size=scanner.nextInt();
		System.out.println("Enter the elements of an array");
		int array[]= new int[size];
				for(int i=0;i<size;i++) {
					array[i]=scanner.nextInt();
				}
		int sum=0;
		for(int i:array)
		{
			sum=sum+i;
		}
		System.out.println("sum of array elements are "+sum);
	}

}
