package thisKeywordConcepts;

class callingObjects
{
	public void getName()
	{
	 System.out.println("Studytonight");
	}

	public callingObjects display()
	{
	 // return current object
	 return this;
	}
	
	public static void main(String[] args) {
		callingObjects d = new callingObjects();
		callingObjects d1 = d.display();
		d1.getName();
	}
}
	