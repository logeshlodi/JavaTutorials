package io.github.logeshlodi.javacore.lesson04_constructors;

public class ConstructorBasicsExample {
	
	/*
	 * public ConstructorBasicsExample() { this.x = 1000; }
	 */
	
	
	protected ConstructorBasicsExample(int x) {
		this.x = x;
	}
	public ConstructorBasicsExample(int x, String s) {
		this.x = x;
		this.name = s;
	}
	
	int x;
	String name;
	
	void display() {
		System.out.println(x+ "--> "+ name);
	}
	public static void main(String[] args) {
		ConstructorBasicsExample ls = new ConstructorBasicsExample(1000);
		ls.display();
		ConstructorBasicsExample ls1 = new ConstructorBasicsExample(100, "LetCode");
		ls1.display();
	}

}
