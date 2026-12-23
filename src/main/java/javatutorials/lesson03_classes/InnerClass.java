package javatutorials.lesson03_classes;

/*
 * 
 *  Inner class
 *  Member class
 *  Static class
 *  Anonymous
 *  
 */

class Outer {
	static int a;

	public static void show() {
		System.out.println("Outer Class");
	}

	static class Inner // Outer$Inner.class
	{
		public void display() {
			System.out.println("Inner Class");
		}
	}
}

public class InnerClass {
	// variable , method , class
	public static void main(String[] args) {
		Outer obj = new Outer();
		//obj.show();
		Outer.show(); //Static method can call by Class Level

		// Outer.Inner obj1 = obj.new Inner(); //Non-Static Inner Class
		Outer.Inner obj1 = new Outer.Inner(); //Static Inner Class
		obj1.display();
	}
}
