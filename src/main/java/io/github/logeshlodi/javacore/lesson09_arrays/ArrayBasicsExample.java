package io.github.logeshlodi.javacore.lesson09_arrays;

import java.util.Arrays;

public class ArrayBasicsExample {
	
	public static void main(String[] args) {
		
		int a[] = new int[4];
		a[0] = 100;
		a[1] = 200;
		a[2] = 300;
		a[3] = 300;
//		a[4] = 500;
//		System.out.println(a);
		System.out.println(Arrays.toString(a));
		
		
		
		String[] guns = {"AKM","AUG", "AWM", "Groza", "M416", "scar-l", "dbs"};
		System.out.println(guns);
		System.out.println(Arrays.toString(guns));

		// Copying: Arrays.copyOf makes a new array (longer copies are padded with 0 or null).
		int[] copy = Arrays.copyOf(a, 6);
		int[] part = Arrays.copyOfRange(a, 1, 3);
		System.out.println("copyOf: " + Arrays.toString(copy) + ", copyOfRange: " + Arrays.toString(part));
		
		
		//		System.out.println(guns[4]);
//		System.out.println(guns[0]);
//		System.out.println(guns.length);
//		System.out.println(guns[guns.length-1]);
		
		
		
	}

}
