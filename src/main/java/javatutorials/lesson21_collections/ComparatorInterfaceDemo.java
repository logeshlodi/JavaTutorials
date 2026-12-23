package javatutorials.lesson21_collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;;


public class ComparatorInterfaceDemo 
{
	public static void main(String[] args)
	{
		List<Integer> values = new ArrayList<>();  // Mutable
		values.add(404);
		values.add(908);
		values.add(639);
		values.add(265);
		
		Comparator<Integer> c = new Comparator<Integer>()
		{
			public int compare(Integer i , Integer j)
			{
				// Compare by last digit. Integer.compare returns a negative number, 0 or a positive number,
				// and 0 for equal values, which "i%10 > j%10 ? 1 : -1" never did.
				return Integer.compare(i % 10, j % 10);
			}
		};
		
		// The same comparator as a lambda, and then with the Comparator helper methods (Java 8+).
		values.sort(c);
		values.sort((i, j) -> Integer.compare(i % 10, j % 10));
		values.sort(Comparator.comparingInt(i -> i % 10));
		
		for(Integer o : values)
		{
			System.out.println(o);

		}
	}
}
