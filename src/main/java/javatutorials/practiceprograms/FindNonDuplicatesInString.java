package javatutorials.practiceprograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

// Renamed in 2026 from FindDuplicats: FindDuplicatesCharInString.java has a class with the same name.
// The new name FindNonDuplicats is the one you chose on your laptop (December 2026).
class FindNonDuplicats
{
	public static void dupChar(String s)
	{
		Map<Character,Integer> map=new HashMap<>();
		char[] ch=s.toCharArray();
		for(char c:ch)
		{
			if(map.containsKey(c))
			{
				map.put(c, map.get(c)+1);
			}else
			{
				map.put(c, 1);
			}
		}
		Set<Character> set=map.keySet();
		for(char c1:set)
		{
			if(map.get(c1)>1)
			{
				System.out.println(c1+" is "+map.get(c1)+" times");
			}
		}
		
	}
}
public class FindNonDuplicatesInString 
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any String Here ");
		String str=sc.nextLine();
		FindNonDuplicats fd=new FindNonDuplicats();
		fd.dupChar(str);

     }
}
