package io.github.logeshlodi.javacore.practice.strings;

import java.util.Scanner;

public class ConvertLowerCaseToUpperWithoutMethodsExample
{
    // Fixed in 2026: the old loop looked for a '\0' terminator, which Java strings don't have, so it ran past
    // the end of the array; it also turned capitals into small letters, the opposite of this program's name.
    public static void lowerCase(char str[])
    {
    	for(int i=0;i<str.length;i++)
    	{
    		if(str[i]>='a' && str[i]<='z')
    		{
    		  str[i] -=32;
    		}
    	}
    	System.out.println(new String(str));
    }
	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter String ");
		String str=scanner.nextLine();
		char[] st=str.toCharArray();
		lowerCase(st);
		
	}

}
