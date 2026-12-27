package io.github.logeshlodi.javacore.lesson27_programs;

public class SwapNumbersWithArithmeticExample {
	
	int num1=3;
	int num2=6;

	public void swapNumbers1(){
		System.out.println(num1 +" "+num2);
		num1=num1+num2;
		num2=num1-num2;
		num1=num1-num2;
		System.out.println(num1 +" "+num2);	
	}
		
	public void swapNumbers2(){
		System.out.println(num1 +" "+num2);
		num1=num1*num2;
		num2=num1/num2;
		num1=num1/num2;
		System.out.println(num1 +" "+num2);
	}
	
	public static void main(String[] args) {
		
		SwapNumbersWithArithmeticExample swapNumbers= new SwapNumbersWithArithmeticExample();
		swapNumbers.swapNumbers1();
		swapNumbers.swapNumbers2();
	}

}
