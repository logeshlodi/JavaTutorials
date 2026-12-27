package io.github.logeshlodi.javacore.lesson27_programs;

public class SwapTwoNumbersExample {

	public static void main(String[] args) {
		
		// method 1 with 3rd variable
		int a = 10, b = 20, temp = 0;
		System.out.printf("%n Before Swapping a=%d and b=%d ", a, b);
		temp = a;
		a = b;
		b = temp;
		System.out.printf("%n After Swapping a=%d and b=%d ", a, b);
		
		// method 2 Without 3rd variable a=a+b; b=a-b; a=a-b;
		int c = 98, d = 78;
		System.out.printf("%n Before Swapping c=%d and d=%d ", c, d);
		c = c + d;
		d = c - d;
		c = c - d;
		System.out.printf("%n After Swapping c=%d and d=%d ", c, d);
	}

}