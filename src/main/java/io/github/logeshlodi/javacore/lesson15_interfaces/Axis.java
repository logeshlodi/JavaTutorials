package io.github.logeshlodi.javacore.lesson15_interfaces;

public class Axis implements Rbi {
	
	
	public void interestFreeLoan() {
//		Rbi.UPILimit = 1;
		System.out.println("Free loan");
	}

	@Override
	public void aadharMandatory() {
		System.out.println("Aadhar added");
		
	}

	@Override
	public boolean panMandatory() {
		return true;
	}

	@Override
	public void aadharMandatory(boolean a) {
		// TODO Auto-generated method stub
		
	}

}
