package io.github.logeshlodi.javacore.practice.arrays;

import java.util.Scanner;

class DescendingOrder
{
	public static void desendingOrder(int[] a,int number)
	{
	int temp=0;	
		for(int i=0;i<number;i++)
		{
			for(int j=i+1;j<number;j++)
			{
				if(a[i]<a[j])
				{
				temp=a[i];
				a[i]=a[j];
				a[j]=temp;
				}
			}
		}
		System.out.println("Descending Order");
		for(int c:a)
		{
			System.out.println(c);
		}
	}
}
public class SortArrayDescendingOrderExample 
{

	public static void main(String[] args)
	{
		DescendingOrder descendingOrder=new DescendingOrder();
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter size of an array");
		int size=scanner.nextInt();
		System.out.println("Enter array elements....");
		int[] arr=new int[size];
		for(int i=0;i<size;i++)
		{
			arr[i]=scanner.nextInt();
		}
		descendingOrder.desendingOrder(arr,size);
	}

}
