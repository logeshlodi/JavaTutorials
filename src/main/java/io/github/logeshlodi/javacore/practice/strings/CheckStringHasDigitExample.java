package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CheckStringHasDigitExample
{

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any String");
		String text=scanner.nextLine();
		char []y=text.toCharArray();
		int size=y.length;
		int i=0;
		while(i!=size)
		{
			if(y[i]>='0' && y[i]<='9')
			{
				++i;
			}else
			{
				System.out.println("It is not String Integer");
				System.exit(0);
			}
		}
	   System.out.println("It is String Integer");
	}

}
