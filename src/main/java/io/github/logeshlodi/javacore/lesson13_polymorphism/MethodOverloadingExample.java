package io.github.logeshlodi.javacore.lesson13_polymorphism;

class DisplayOverloading {
	
	public void disp(char c) {
		System.out.println(c);
	}

	public void disp(char c, int num) {
		System.out.println(c + " " + num);
	}

	public void disp(int num, char c) {
		System.out.println(num + " " + c);
	}

	public void disp(int c) {
		System.out.println(c);
	}
	
}

public class MethodOverloadingExample {

	public static void main(String[] args) {

		DisplayOverloading obj = new DisplayOverloading();
		obj.disp('a');
		obj.disp('a', 10);
		obj.disp(5);
		obj.disp(52, 'y');

	}

}
