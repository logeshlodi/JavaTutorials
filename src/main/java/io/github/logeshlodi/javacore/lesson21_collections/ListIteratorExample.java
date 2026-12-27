package io.github.logeshlodi.javacore.lesson21_collections;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorExample {

	public static void main(String[] args) {
		
		
		List<String> listWeekDays = new ArrayList<String>();
		listWeekDays.add("Monday");
		listWeekDays.add("Tuesday");
		listWeekDays.add("Wednesday");
		listWeekDays.add("Thursday");
		listWeekDays.add("Friday");
		 
		//Iterate using hasNext and next methods of ListIterator
		ListIterator<String> listIterator = listWeekDays.listIterator();
		 
		//iterate using hasNext and next methods
		while(listIterator.hasNext()){
		    System.out.println( listIterator.next() );
		}
		System.out.println("============================================");
		
        //Reverse direction using the hasPrevious and previous methods of ListIterator
		ListIterator<String> backlistIterator = 
		            listWeekDays.listIterator( listWeekDays.size() );
		 
		/*
		 * iterate in backward direction using hasPrevious 
		 * and previous methods
		 */
		while(backlistIterator.hasPrevious()){
		    System.out.println( backlistIterator.previous() );
		}
		System.out.println("============================================");
		
		//Remove an element while iterating using ListIterator using the remove method
		ListIterator<String> removelistIterator = listWeekDays.listIterator();
		 
		String strDay = null;
		while( removelistIterator.hasNext() ){
		    
		    //get the current element
		    strDay = removelistIterator.next();
		    
		    if(strDay.equals("Wednesday")){
		        //remove an element using remove method
		    	removelistIterator.remove();
		    }
		}
		 
		System.out.println("List contains: " + listWeekDays);
		System.out.println("============================================");
	

	}

}
