package javatutorials.lesson11_encapsulation;

//Encapsulation -> Binding data with method
class Emp {
	private int rollno;
	private String name;

	public int getRollno() {
		System.out.println("user is accessing the value");
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
		System.out.println("value of rollno changed");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	// Getters and Setters

	// public void setRollno(int r)
	// {
	// rollno = r;
	// }
	// public int getRollno()
	// {
	// return rollno;
	// }
}

public class EncapsulationDemo {
	public static void main(String[] args) {
		Emp s1 = new Emp();
		s1.setRollno(2);
		s1.setName("Navin");

		System.out.println(s1.getRollno());
		System.out.println(s1.getName());
	}
}