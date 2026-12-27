package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class DeleteAllOccurrencesOfCharacterExample
{

	public static void main(String[] args) 
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any String");
		String text=scanner.nextLine();
		char y[]=text.toCharArray();
		int size=y.length;
		System.out.println("Enter key String");
	    char key=scanner.next().charAt(0);
		int i=0;
		String result="";
		while(i!=size)
		{
		   if(y[i]!=key) 
		   {
			result=result+y[i] ;
		   }
		   ++i;
		}
		
   System.out.println(result);
	}

}
