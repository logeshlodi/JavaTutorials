package io.github.logeshlodi.javacore.lesson27_programs;

public class SwapNumbersWithArithmeticExample {
	
	int firstNumber=3;
	int secondNumber=6;

	public void swapNumbers1(){
		System.out.println(firstNumber +" "+secondNumber);
		firstNumber=firstNumber+secondNumber;
		secondNumber=firstNumber-secondNumber;
		firstNumber=firstNumber-secondNumber;
		System.out.println(firstNumber +" "+secondNumber);	
	}
		
	public void swapNumbers2(){
		System.out.println(firstNumber +" "+secondNumber);
		firstNumber=firstNumber*secondNumber;
		secondNumber=firstNumber/secondNumber;
		firstNumber=firstNumber/secondNumber;
		System.out.println(firstNumber +" "+secondNumber);
	}
	
	public static void main(String[] args) {
		
		SwapNumbersWithArithmeticExample swapNumbers= new SwapNumbersWithArithmeticExample();
		swapNumbers.swapNumbers1();
		swapNumbers.swapNumbers2();
	}

}
