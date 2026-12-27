package io.github.logeshlodi.javacore.practice.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class ArrayListExample {

	public static void main(String[] args) 
	{ 
		ArrayList<Integer> al2=new ArrayList<>();
		System.out.println("capcity "+al2.size());
		ArrayList<Integer> al1=new ArrayList<>(22);
		System.out.println("capcity "+al1.size());
		ArrayList<Integer> list=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,89));
		list.add(9);
		list.add(1,90);
		list.add(3);
		list.remove(6);
		System.out.println(list.size());
		System.out.println(list);
		System.out.println(list);
		Iterator<Integer> itr=list.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		System.out.println(list.contains(88));
		Object[] obj=list.toArray();
		System.out.println(Arrays.toString(obj));
		for(Object ch:obj)
		{
			System.out.println(ch);
		}
		System.out.println("getting Object    "+list.get(6));
		list.removeAll(list);
        System.out.println(list);
	}

}
