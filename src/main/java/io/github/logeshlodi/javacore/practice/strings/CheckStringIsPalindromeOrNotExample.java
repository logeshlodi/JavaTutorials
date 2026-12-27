package io.github.logeshlodi.javacore.practice.strings;


public class CheckStringIsPalindromeOrNotExample {

 	public static void main(String[] args) {
    String firstText="saippuaki ikauppias";
    String text=firstText.replace(" ", "");
    char[] c=text.toCharArray();
    int size=c.length;
    char[]rev=new char[size];
    for(int i=0;i<size;i++)
    {
    	rev[i]=c[size-1-i];
    }
    System.out.println(rev);
    for(int i=0;i<size;i++)
    {
    if(c[i]==rev[i])
    {

		   System.out.println("It is  palindrome");
		   System.exit(0);
	   }
	   else
	   {
		   i++;
		   continue;
	   }
	}
	System.out.println("It is a not palindrome");
	}
 	}

