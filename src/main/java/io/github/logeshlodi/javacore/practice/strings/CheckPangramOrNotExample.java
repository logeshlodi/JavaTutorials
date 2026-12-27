package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class CheckPangramOrNotExample 
{

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter any pangram");
		String text=scanner.nextLine();
		// Fixed in 2026: the loop below never moved to the next character (endless loop), and "- 65" only works
		// for capital letters. Lower-casing first and skipping anything that is not a letter fixes both.
		text=text.replaceAll(" ", "").toLowerCase();
		char [] y=text.toCharArray();
		int size=y.length;
		char [] a= {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
		int i=0;
		while(i!=size)
		{
			if(y[i]>='a' && y[i]<='z')
			{
				a[y[i]-'a']=1;
			}
			i++;
		}
	   i=0;
	   while(i!=26)
	   {
		   if(a[i]==1)
		   {
			   i++;
		   }else
		   {
			System.out.println("It is not pangram"); 
			System.exit(0);
		   }
		   
	   }
	   System.out.println("It is a pangram");

	}

}
