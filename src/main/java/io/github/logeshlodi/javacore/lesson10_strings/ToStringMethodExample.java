package io.github.logeshlodi.javacore.lesson10_strings;

class Employee {

	int employeeCode;
	String employeeName;

	public Employee(int employeeCode, String employeeName) // Creating Constructor
	{
		this.employeeCode = employeeCode;
		this.employeeName = employeeName;
	}

	@Override
	public String toString() {
		return "Employee Code = " + employeeCode + ", Employee Name = " + employeeName + "";
	}

}

public class ToStringMethodExample {

	public static void main(String[] args) {

		Employee emp = new Employee(123, "Logesh");
		System.out.println(emp);

	}

}
