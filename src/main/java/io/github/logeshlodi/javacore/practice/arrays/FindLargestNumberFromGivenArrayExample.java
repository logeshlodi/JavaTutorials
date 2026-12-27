package io.github.logeshlodi.javacore.practice.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class FindLargestNumberFromGivenArrayExample 
{

	public static void main(String[] args)
	{
		int array[]= {4,23,456,12,36};
		
		int LargeNum=0;
		int SecondLargeNum=0;
		// Fixed in 2026: the loop ran to i <= array.length (one past the end), and the else branch overwrote the
		// largest number with the second largest. The results are now printed once, after the loop.
		for(int i=0;i<array.length;i++)
		{
			if(LargeNum<array[i])
			{
				SecondLargeNum=LargeNum;
				LargeNum=array[i];
			}else if(SecondLargeNum<array[i])
			{
				SecondLargeNum=array[i];
			}
		}
		System.out.println("Fisrt large Number"+LargeNum);
		System.out.println("Second Large Number"+SecondLargeNum);
  }
}