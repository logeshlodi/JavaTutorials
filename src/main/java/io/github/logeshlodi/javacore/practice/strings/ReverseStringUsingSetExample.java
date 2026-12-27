package io.github.logeshlodi.javacore.practice.strings;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class ReverseStringUsingSetExample {

	public static void main(String[] args) {
		String text="Omprakasaaah";
		char[] ch=text.toCharArray();
		List<char[]> list=Arrays.asList(ch);
		Set<char[]> set=new LinkedHashSet<>(list);
		for(char[] o:set)
		{
			System.out.print(o);
		}
		
	}

}
