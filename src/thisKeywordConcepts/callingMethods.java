package thisKeywordConcepts;

class callingMethods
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
		callingMethods d = new callingMethods();
		d.display();
	}
}
	