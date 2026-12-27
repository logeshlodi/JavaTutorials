package io.github.logeshlodi.javacore.practice.collections;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class MapExample
{

	public static void main(String[] args)
	{
		String text="Aradhaya";
		int size=text.length();
		char x[]=text.toCharArray();
		Map<Character,Integer> map=new TreeMap<>();
		int i=0;
		while(i!=size)
		{
			if(map.containsKey(x[i])==false)
			{
				map.put(x[i], 1);
			}else
			{
		    int oldval=map.get(x[i]);
		    int newval=oldval+1;
		    map.put(x[i],newval);
		    }
			i++;
		}
		Set<Map.Entry<Character,Integer>> heap=map.entrySet();
		for(Map.Entry<Character,Integer> data:heap)
		{
		System.out.println(data.getKey()+":"+data.getValue());
		}
	}

}
