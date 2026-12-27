package io.github.logeshlodi.javacore.practice.arrays;

import java.util.Arrays;

public class ArraysOfArraysExample
{

	public static void main(String[] args) 
	{
		int [] a= {1,4,55};
		int [] b= {23,4,5};
		System.out.println(a);
		System.out.println(Arrays.toString(a));
		System.out.println(b);
		System.out.println(Arrays.toString(b));
		int [] [] c= {a,b};
		System.out.println(c);
       System.out.println(Arrays.deepToString(c));	
      int [] [] [] d= { {b} ,c}; // Fixed in 2026: was { b, c }, but each element of an int[][][] must be an int[][]
      System.out.println(Arrays.deepToString(d));
      // Second way (your laptop fix, December 2026): leave b out, so the int[][][] holds only the int[][] c.
      int [] [] [] e= { c};
      System.out.println(Arrays.deepToString(e));
       
       
       

	}

}
