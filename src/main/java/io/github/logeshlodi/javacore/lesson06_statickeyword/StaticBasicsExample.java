package io.github.logeshlodi.javacore.lesson06_statickeyword;

public class StaticBasicsExample {
	
	int instanceCount = 0;
	static int staticCount =0;
	
	void counter() {
		instanceCount++;
		staticCount++;
		System.out.println("non-static => "+instanceCount+ " static => "+staticCount);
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
