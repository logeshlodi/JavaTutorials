package io.github.logeshlodi.javacore.practice.strings;


public class ReverseStringWithoutApiExample {

	public static void main(String[] args) {
		String text="Learn Java Coding";
		char[] ch=text.toCharArray();
	    int size=ch.length;	
	    char[] rev=new char[size] ;
	    for(int i=0;i<size;i++)
	    {
	    	rev[i]=ch[size-1-i];
	    }
		System.out.println(rev);
		}

}
