package io.github.logeshlodi.javacore.lesson06_statickeyword;

class Employee {

	int eid;
	String ename;
	int salary;
	
	static String ceo;
	static String company;

	static {

		company = "TCS";
		System.out.println("In Static - Company");
	}

	static {

		ceo = "Alex";
		System.out.println("In Static - CEO");
	}

	public void show() {
		
		System.out.println(eid + " : " + ename + " : " + salary + " : " + ceo + " : " + company);
	}

	
	public Employee() {
		System.out.println("In Constructor");
	}

}

public class StaticExample {

	public static void main(String[] args) {

		Employee logesh = new Employee();
		logesh.eid = 7;
		logesh.ename = "Logesh";
		logesh.salary = 15000;

		Employee lodi = new Employee();
		lodi.eid = 17;
		lodi.ename = "Lodi";
		lodi.salary = 15000;

		//Instead of Object name use Class name directly for Static variable
		// Employee.ceo = "Mahesh"; 

		logesh.show();
		lodi.show();

	}

}
