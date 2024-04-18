package thisKeywordConcepts;

class callingConstructor
{

	callingConstructor ()
	{
		// Calling constructor
		this("Studytonight");
	}

	callingConstructor(String str){

		System.out.println(str);

	}

	public static void main(String[] args) {
		callingConstructor d = new callingConstructor();
	}
}
