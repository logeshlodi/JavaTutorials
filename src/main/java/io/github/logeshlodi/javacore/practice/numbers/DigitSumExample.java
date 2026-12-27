package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class DigitSumExample
{
 public static void main(String[] args)
 {
	 int sum=0;
	 Scanner scanner=new Scanner(System.in);
	 System.out.println("Enter a number");
	 int m=scanner.nextInt();
	 int number;
	 while( m>0)
	 {
		
		 number=m%10;
		 sum=sum+number;
		 m=m/10;
	 }
	 System.out.println("sum of digits :"+sum);
 }
}
