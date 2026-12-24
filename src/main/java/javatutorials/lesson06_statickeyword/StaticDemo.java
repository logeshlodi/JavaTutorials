package javatutorials.lesson06_statickeyword;

class Emp {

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

	
	public Emp() {
		System.out.println("In Constructor");
	}

}

public class StaticDemo {

	public static void main(String[] args) {

		Emp logesh = new Emp();
		logesh.eid = 7;
		logesh.ename = "Logesh";
		logesh.salary = 15000;

		Emp lodi = new Emp();
		lodi.eid = 17;
		lodi.ename = "Lodi";
		lodi.salary = 15000;

		//Instead of Object name use Class name directly for Static variable
		// Emp.ceo = "Mahesh"; 

		logesh.show();
		lodi.show();

	}

}
