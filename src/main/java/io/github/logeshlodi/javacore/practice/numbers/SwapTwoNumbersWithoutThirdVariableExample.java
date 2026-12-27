package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class SwapTwoNumbersWithoutThirdVariableExample
{

	public static void main(String[] args) 
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter First Number ");
        int first=scanner.nextInt();
        System.out.println("Enter Second Number ");
        int second=scanner.nextInt();
        System.out.print("Before Swapping is ");
        System.out.println(first+ " " +second);
        first=first+second;
        second=first-second;
        first=first-second;
        System.out.print("After Swapping is ");
        System.out.println(first+ " " +second);
	}

}
