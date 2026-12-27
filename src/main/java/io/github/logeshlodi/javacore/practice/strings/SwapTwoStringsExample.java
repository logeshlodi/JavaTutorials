package io.github.logeshlodi.javacore.practice.strings;


public class SwapTwoStringsExample
{

	public static void main(String[] args)
	{
		String firstText="om prakash";
		String secondText="Suresh kumar";
		String temp="";
      //using temp variables
	  System.out.println("Before Swapping "+firstText+","+secondText);
	  temp=firstText;
	  firstText=secondText;
	  secondText=temp;;
	  System.out.println("Before Swapping "+firstText+","+secondText);
	  
	}

}
