package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class CheckEvenOrOddNumberExample
{

	public static void main(String[] args) 
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any  Number ");
        int number=scanner.nextInt();
        if(number%2==0)
        {
        	System.out.println("It is a even Number");
        }else
        {
        	System.out.println("It is a Odd Number");
        }
	}

}
