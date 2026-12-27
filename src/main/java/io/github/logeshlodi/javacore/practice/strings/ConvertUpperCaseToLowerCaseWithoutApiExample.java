package io.github.logeshlodi.javacore.practice.strings;


public class ConvertUpperCaseToLowerCaseWithoutApiExample
{

	public static void main(String[] args)
	{
		String text="LEARN JAVA CODING";
		char[] ch=text.toCharArray();
		int size=ch.length;
		int i=0;
		while(i!=size)
		{
			ch[i]=(char)(ch[i]-32);
			i++;
		}
		System.out.println(ch);
	}

}
