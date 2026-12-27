package io.github.logeshlodi.javacore.practice.strings;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

// Renamed in 2026 from FindDuplicats: FindDuplicateCharactersInStringExample.java had a class with the same name.
// On your laptop you chose FindNonDuplicats (December 2026); the shared naming convention then made it
// NonDuplicateCharacterFinder.
class NonDuplicateCharacterFinder
{
	public static void dupChar(String text)
	{
		Map<Character,Integer> map=new HashMap<>();
		char[] ch=text.toCharArray();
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
public class FindNonDuplicatesInStringExample 
{

	public static void main(String[] args)
	{
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter any String Here ");
		String str=scanner.nextLine();
		NonDuplicateCharacterFinder fd=new NonDuplicateCharacterFinder();
		fd.dupChar(str);

     }
}
