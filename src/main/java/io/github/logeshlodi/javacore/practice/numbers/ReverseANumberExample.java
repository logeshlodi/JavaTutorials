package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class ReverseANumberExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any Number...");
		int number=scanner.nextInt();
		int remainder,reversed=0;
        while(number>0)
        {
        	remainder=number%10;
        	reversed=reversed*10+remainder;
        	number=number/10;
        }
        System.out.println("Reverse a number is "+reversed);

	}

}
