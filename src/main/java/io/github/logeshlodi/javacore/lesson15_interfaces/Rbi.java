package io.github.logeshlodi.javacore.lesson15_interfaces;

public interface Rbi {
	int UPILimit = 100000;
	
	void aadharMandatory();
	
	void aadharMandatory(boolean a);
	
	boolean panMandatory();
	
	default void housingLoan(){
		System.out.println("get loan");
	}
	
	static void bikeLoan(){
		System.out.println("bike loan");
	}

}
