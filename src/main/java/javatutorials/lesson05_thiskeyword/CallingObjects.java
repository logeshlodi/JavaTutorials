package javatutorials.lesson05_thiskeyword;

class CallingObjects
{
	public void getName()
	{
	 System.out.println("Studytonight");
	}

	public CallingObjects display()
	{
	 // return current object
	 return this;
	}
	
	public static void main(String[] args) {
		CallingObjects d = new CallingObjects();
		CallingObjects d1 = d.display();
		d1.getName();
	}
}
	