package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class FindSquareCubeSqrtExample 
{

	static public  void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any Integer Number ");
        int number=scanner.nextInt();
        System.out.println("Square of "+number+" is "+Math.pow(number, 2));
        System.out.println("cube of "+number+" is "+Math.pow(number, 3));
        System.out.println("Square Root of "+number+" is "+Math.sqrt(number));
	}

}
