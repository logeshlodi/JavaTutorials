package io.github.logeshlodi.javacore.practice.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

public class LinkedHashSetExample
{

	public static void main(String[] args)
	{
		List<String> list=new ArrayList<>(Arrays.asList("papa","dada","kaka"));
		
		LinkedHashSet<String> lh=new LinkedHashSet<>(list);
		lh.add("poka");
		System.out.println(lh);
		Iterator<String> itr=lh.iterator(); // Fixed in 2026: was iterator<>(), which does not compile
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
	}

}
