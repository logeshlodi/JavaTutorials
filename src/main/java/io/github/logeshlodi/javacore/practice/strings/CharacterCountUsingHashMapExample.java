package io.github.logeshlodi.javacore.practice.strings;

import java.util.HashMap;
import java.util.Map;

public class CharacterCountUsingHashMapExample 
{

	public static void main(String[] args) 
	{
		String text ="naveen";
		HashMap<Character,Integer> map=new HashMap<>();
	    char c[]=text.toCharArray();
	    int size=c.length;
	    int i=0;
	    while(i!=size)
	    {
	    	if(map.containsKey(i)==false)
	    	{
	    		map.put(c[i],1);
	    	}else
	    	{
	    		int old=map.get(i);
	    		int newvalue=old+1;
	    		map.put(c[i],newvalue);
	    	}
	    	i++;
	    }
	    System.out.println(map);
	}

}
