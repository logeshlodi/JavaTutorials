package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class CheckReversalEqualExample {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any Number");
		int number=scanner.nextInt();
		int Orginal=number;
		int remainder,reversed=0;
		while(number>0)
		{
			remainder=number%10;
			reversed=reversed*10+remainder;
			number=number/10;
		}
		System.out.println("Reverse Number is "+reversed);
		if(Orginal==reversed)
		{
			System.out.println("It is Reverse is Equal");
		}else
		{
			System.out.println("It is Reverse is Not eqaul");
		}
	}

}
