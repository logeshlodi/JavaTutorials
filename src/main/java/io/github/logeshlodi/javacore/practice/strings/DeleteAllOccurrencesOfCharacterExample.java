package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class DeleteAllOccurrencesOfCharacterExample
{

	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter any String");
		String x=s.nextLine();
		char y[]=x.toCharArray();
		int size=y.length;
		System.out.println("Enter key String");
	    char key=s.next().charAt(0);
		int i=0;
		String res="";
		while(i!=size)
		{
		   if(y[i]!=key) 
		   {
			res=res+y[i] ;
		   }
		   ++i;
		}
		
   System.out.println(res);
	}

}
