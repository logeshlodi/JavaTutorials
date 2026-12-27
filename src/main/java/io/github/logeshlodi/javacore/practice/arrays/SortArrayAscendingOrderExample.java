package io.github.logeshlodi.javacore.practice.arrays;

import java.util.Scanner;

public class SortArrayAscendingOrderExample
{
	public static void arrayAscending(int[]arr,int number)
	{
	int	temp=0;
	     	for(int i=0;i<number;i++)
	     	{
	     		for(int j=i+1;j<number;j++)
	     		{
	     			if(arr[i]>arr[j])
	     			{
	     			    	temp=arr[i];
	     			    	arr[i]=arr[j];
	     			    	arr[j]=temp;
	     			    	
	     			}
	     		}
	     	}
	     	System.out.println("Ascending Order:");
			for (int i = 0; i < number; i++) 
			{
				System.out.println(arr[i]);
			}
	}
	
	public static void main(String[] args) 
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter size of an array");
		int number=scanner.nextInt();
		System.out.println("enter array elemnts");
		int[] arr=new int[number];
		for(int i=0;i<number;i++)
		{
			arr[i]=scanner.nextInt();
		}
		arrayAscending(arr,number);
	}

}
