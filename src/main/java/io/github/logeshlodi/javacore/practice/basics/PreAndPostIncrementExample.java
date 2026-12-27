package io.github.logeshlodi.javacore.practice.basics;


public class PreAndPostIncrementExample
{

	public static void main(String[] args)
	{
		//Pre Increment
		//pre(++a) means increment first use later
		int first,second;
	    first=5;
	    second=++first;
       System.out.println(second);
       //Post Increment
       //post(c++) means use first increment later
       int third,fourth;
	    third=5;
	    third++;
	    fourth=third++;
      System.out.println(fourth);
	}

}
