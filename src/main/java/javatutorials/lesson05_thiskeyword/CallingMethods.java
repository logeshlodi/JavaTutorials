package javatutorials.lesson05_thiskeyword;

class CallingMethods
{
	public void getName()
	{
	 System.out.println("Studytonight");
	}

	public void display()
	{
	 this.getName();
	}
	
	public static void main(String[] args) {
		CallingMethods d = new CallingMethods();
		d.display();
	}
}
	