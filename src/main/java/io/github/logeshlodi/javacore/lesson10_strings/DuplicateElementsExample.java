package io.github.logeshlodi.javacore.lesson10_strings;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElementsExample {

	String[] elements={"s","a","s","a"};

	int length= elements.length;
	int duplicateCount=0;
	
	public void findRepeatdElements(){
		System.out.println("Duplicate Elements are :");
		for(int i=0;i<length;i++){
			for(int j=i+1;j<length;j++){
				// equals() compares the text. == compares references and only seems to work here because the
				// literals are interned; it fails for strings built at runtime.
				if(elements[i].equals(elements[j])){
					System.out.println(elements[j]);
					duplicateCount++;
				}
			}

		}
		System.out.println("Duplicate count : " + duplicateCount);
	}

	
	public void usingCollection(){
		String[] elements={"s","a","s","a"};
		Set<String> set= new HashSet<>();
		for(int i=0;i<elements.length;i++){
			if(set.add(elements[i])){
				
			}else{
				System.out.println(elements[i]+"  is duplicate");
			}
		}
		
	}
	
	public static void main(String[] args) {

		DuplicateElementsExample elements= new DuplicateElementsExample();
		elements.findRepeatdElements();
		elements.usingCollection();

	}

}
