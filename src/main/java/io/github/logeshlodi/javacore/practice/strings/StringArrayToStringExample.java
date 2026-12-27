package io.github.logeshlodi.javacore.practice.strings;


public class StringArrayToStringExample 
{

	public static void main(String[] args)
	{
	String [] arr={"om prakash" , "subani" , "naveen"};
	String firstText=String.join(" " , arr);
	String secondText=String.join("," , arr);
	System.out.println(arr);
	System.out.println(firstText);
	System.out.println(secondText);
	}

}
