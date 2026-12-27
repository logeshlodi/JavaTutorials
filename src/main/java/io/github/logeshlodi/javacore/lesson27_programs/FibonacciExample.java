package io.github.logeshlodi.javacore.lesson27_programs;

public class FibonacciExample {
	public static void main(String[] args) {
		
		int f1 = 0; // for 1st number
		int f2 = 1; // for 2nd number
		int f3;
		int number = 10;
		System.out.print("Fibnocci series " + f1 + " , " + f2);
		for (int i = 2; i < number; i++) {
			f3 = f1 + f2;
			System.out.print(" , " + f3);
			f1 = f2;
			f2 = f3;
			
		}
	}
}