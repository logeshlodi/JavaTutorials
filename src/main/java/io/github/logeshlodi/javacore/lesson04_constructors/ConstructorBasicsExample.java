package io.github.logeshlodi.javacore.lesson04_constructors;

public class ConstructorBasicsExample {
	
	/*
	 * public ConstructorBasicsExample() { this.x = 1000; }
	 */
	
	
	protected ConstructorBasicsExample(int number) {
		this.number = number;
	}
	public ConstructorBasicsExample(int number, String text) {
		this.number = number;
		this.name = text;
	}
	
	int number;
	String name;
	
	void display() {
		System.out.println(number+ "--> "+ name);
	}
	public static void main(String[] args) {
		ConstructorBasicsExample ls = new ConstructorBasicsExample(1000);
		ls.display();
		ConstructorBasicsExample ls1 = new ConstructorBasicsExample(100, "LetCode");
		ls1.display();
	}

}
