package io.github.logeshlodi.javacore.practice.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public class HashSetExample {

	public static void main(String[] args) 
	{
		ArrayList<Integer> ll=new ArrayList<>(Arrays.asList(2,3,46,7,8,3,6,8,4));
		HashSet<Integer> h=new HashSet<>(ll);
		h.add(52);
		System.out.println(h);
		Iterator<Integer> itr=h.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
	}

}
