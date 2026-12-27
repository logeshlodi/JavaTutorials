package io.github.logeshlodi.javacore.practice.basics;


public class IncrementDecrementPuzzleExample 
{

	public static void main(String[] args) 
	{
		int first;
		int second;
		first=5;
		second=++first - first++ + --first - ++first;	
		System.out.println(second);

	}

}
