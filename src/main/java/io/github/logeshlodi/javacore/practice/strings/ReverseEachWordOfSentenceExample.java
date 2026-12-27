package io.github.logeshlodi.javacore.practice.strings;

public class ReverseEachWordOfSentenceExample
{
  
   public static void main(String[] args) 
   {
	String  text="Om praksh om";
	String []word=text.split(" ");
	String reverse="";
	for(int i=0;i<word.length;i++)
	{
	  String revWord="";
	  String Words=word[i];
	  for(int j=Words.length()-1;j>=0;j--)
	  {
		  revWord=revWord+Words.charAt(j);
	  }
	reverse=reverse+revWord+" ";
   }
	System.out.println(reverse);
   }}