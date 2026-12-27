package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class AddTwoBinaryNumbersExample 
{

	public static void main(String[] args)
	{
		long first,second;
		int carray=0,i=0;
		int sum[]=new int[10];
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter First Binary Number");
		 first=scanner.nextLong();
		System.out.println("Enter Second Binary Number");
		 second=scanner.nextLong();
		 while(first!=0 || second!=0)
		 {
			 sum[i++] = (int)((first%10+first%10+carray)%2);
			 carray = (int)((second%10+second%10+carray)/2);
			 first=first/10;
			 second=second/10;
		 }
		 if(carray!=0)
		 {
			 sum[i++]=carray;
		 }
		 --i;
		 while(i>0)
		 {
			 System.out.print(sum[i--]);
		 }
		
		 System.out.print("\n");  
	}

}
