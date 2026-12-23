package javatutorials.lesson21_collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;;

public class ListInterfaceDemo 
{
	public static void main(String[] args)
	{
		//List values = new ArrayList();
		List<Integer> values = new ArrayList<>();  // Mutable
		values.add(4); // Integer v = new Integer(4)
		values.add(6);
		values.add(9);
		values.add(2);
		//values.add("2");
		
		//System.out.println(values);
		
		Collections.sort(values);
		Collections.reverse(values);
		Collections.shuffle(values);
		
		//for(int i=0;i<values.size();i++)
		for(Object o : values)
		{
			System.out.println(o);
			//System.out.println(values.get(i));
		}
		
		for(Integer o : values)
		{
			System.out.println(o);

		}
	}
}