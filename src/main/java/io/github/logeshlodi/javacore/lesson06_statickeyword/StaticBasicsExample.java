package io.github.logeshlodi.javacore.lesson06_statickeyword;

public class StaticBasicsExample {
	
	int x = 0;
	static int y =0;
	
	void counter() {
		x++;
		y++;
		System.out.println("non-static => "+x+ " static => "+y);
	}
	
	public static void main(String[] args) {
		StaticBasicsExample ls = new  StaticBasicsExample();
		ls.counter();
		ls.counter();
		System.out.println("Once again created object");
		StaticBasicsExample ls2 = new  StaticBasicsExample();
		ls2.counter();
		ls2.counter();
		StaticBasicsExample ls3 = new  StaticBasicsExample();
		ls3.counter();
		ls3.counter();
		
		
	}

}
