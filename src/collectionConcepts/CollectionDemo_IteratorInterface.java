package collectionConcepts;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionDemo_IteratorInterface 
{
	public static void main(String[] args)
	{
		Collection<Integer> values = new ArrayList<Integer>();
		values.add(4);
		values.add(6);
		values.add(9);
		
//		System.out.println(values);
		
		Iterator<Integer> it = values.iterator();
		
		while(it.hasNext())
		{
		System.out.println(it.next());
		}	
	}
}