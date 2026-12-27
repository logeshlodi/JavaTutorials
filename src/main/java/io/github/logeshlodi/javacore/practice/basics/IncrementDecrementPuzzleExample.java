package io.github.logeshlodi.javacore.practice.basics;


public class IncrementDecrementPuzzleExample 
{

	public static void main(String[] args) 
	{
		int a;
		int b;
		a=5;
		b=++a - a++ + --a - ++a;	
		System.out.println(b);

	}

}
