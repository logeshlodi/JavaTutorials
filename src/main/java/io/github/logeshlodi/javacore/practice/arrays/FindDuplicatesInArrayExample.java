package io.github.logeshlodi.javacore.practice.arrays;

import java.util.Scanner;

public class FindDuplicatesInArrayExample 
{

	public static void main(String[] args) 
	{
	 Scanner scanner=new Scanner(System.in);
	 int arr[]=new int[50];
	 System.out.println("Enter array size");
	 int size=scanner.nextInt();
	 System.out.println("Enter array elements");
	 for(int i=0;i<size;i++)
	 {
		 arr[i]=scanner.nextInt();
	 }
      duplicates(arr,size);
	}

	private static void duplicates(int[] arr, int size)
	{
		System.out.println("After removes duplicates elements are :");
		int count,i;
		for( i=0;i<size;i++)
		{
			count=0;
			for(int j=i+1;j<size;j++)
			{
				if(arr[i]==arr[j] )
					count++;
			}
			// Fixed in 2026: this check was outside the loop (it did not compile, and arr[i] would have been past
			// the end). Printing an element only when it does not appear again keeps one copy of each value.
			// Your laptop fix (December 2026) set count = 0 and kept the check after the loop: that builds, but
			// after the loop i equals size, so arr[i] reads past the end. Inside the loop it checks every element.
			if(count==0) {
				System.out.print(arr[i]+" ");
			}
		}
	}

}
