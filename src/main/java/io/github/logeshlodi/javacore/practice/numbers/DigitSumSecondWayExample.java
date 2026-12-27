package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class DigitSumSecondWayExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any Number...");
		int number=scanner.nextInt();
		int remainder,sum=0;
        while(number>0)
        {
        	remainder=number%10;
        	sum=sum+remainder;
        	number=number/10;
        }
        System.out.println("Digital Suml is  "+sum);

	}

}
