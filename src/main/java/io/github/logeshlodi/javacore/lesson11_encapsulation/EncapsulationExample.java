package io.github.logeshlodi.javacore.lesson11_encapsulation;

class Student {

	private int ssn;
	private String empName;
	private int empAge;

	// Getter and Setter methods
	public int getEmpSSN() {
		return ssn;
	}

	public String getEmpName() {
		return empName;
	}

	public int getEmpAge() {
		return empAge;
	}

	public void setEmpAge(int newValue) {
		empAge = newValue;
	}

	public void setEmpName(String newValue) {
		empName = newValue;
	}

	public void setEmpSSN(int newValue) {
		ssn = newValue;
	}
}

public class EncapsulationExample {

	public static void main(String[] args) {

		Student student = new Student();
		student.setEmpName("Mario");
		student.setEmpAge(32);
		student.setEmpSSN(112233);
		System.out.println("Employee Name: " + student.getEmpName());
		System.out.println("Employee SSN: " + student.getEmpSSN());
		System.out.println("Employee Age: " + student.getEmpAge());

	}

}
