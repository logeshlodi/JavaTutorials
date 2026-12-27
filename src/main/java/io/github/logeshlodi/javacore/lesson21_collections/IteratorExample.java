package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

class Student {

	private String name;
	private int marks;

	public Student(String name, int marks) {
		this.name = name;
		this.marks = marks;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}
}

public class IteratorExample {

	public static void main(String args[]) {

		List<Student> listStudents = new ArrayList<Student>();

		listStudents.add(new Student("Ryan", 70));
		listStudents.add(new Student("Tanya", 84));
		listStudents.add(new Student("Tina", 65));
		listStudents.add(new Student("John", 43));
		listStudents.add(new Student("Shawn", 58));

		/*//Throws NoSuchElementException
		 * Iterator<Student> iterator = listStudents.iterator();
		 * 
		 * while (iterator.hasNext()) {
		 * 
		 * System.out.println(iterator.next().getName() + " " +
		 * iterator.next().getMarks()); }
		 */

		Iterator<Student> iterator = listStudents.iterator();

		Student student = null;
		while(iterator.hasNext()){

			student = iterator.next();
			System.out.println( student.getName() + " " + student.getMarks() );
		}
		System.out.println("============================================");


		HashMap<Integer, String> hMapNumbers = new HashMap<Integer, String>();
		 
		hMapNumbers.put(1, "One");
		hMapNumbers.put(2, "Two");
		hMapNumbers.put(3, "Three");
		 
		/*
		 *  Iterate through all keys of HashMap
		 */
		 
		//get the key set using the keySet method
		Set<Integer> keys = hMapNumbers.keySet();
		 
		//get the iterator using the iterator method
		Iterator<Integer> MapIterator = keys.iterator();
		 
		System.out.println("Iterate through keys of HashMap");
		 
		while( MapIterator.hasNext() ){
		    System.out.println( MapIterator.next() );
		}
		System.out.println("============================================");
	}
}
