package exceptionHandlingConcepts;

class TeluskoException extends Exception
{
	public TeluskoException(String s)
	{
		super(s);
	}
}

public class Exception_UserDefined {
	
	public static void main(String[] args)
	{
		int i,j;
		i=8;
		j=9;
		
		try
		{
			int k = i/j;
			
			if(k == 0)
				throw new TeluskoException("this is not possible");
			
			System.out.println(k);
		}
		catch(TeluskoException e)
		{
			System.out.println("Error " + e.getMessage());
		}
		
	}
}