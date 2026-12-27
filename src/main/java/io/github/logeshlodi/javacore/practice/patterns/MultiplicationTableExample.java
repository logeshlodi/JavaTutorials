package io.github.logeshlodi.javacore.practice.patterns;

import java.util.Scanner;

public class MultiplicationTableExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Which table You Want...");
		int number=scanner.nextInt();
		System.out.println("-----------------------------");
		System.out.println("Multiplication table is ");
		for(int i=1;i<=10;i++)
		{
			System.out.println(number+" * "+i+" = "+number*i);
		}
		System.out.println("--------N---------------------");

	}

}
