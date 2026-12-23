package javatutorials.lesson21_collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Stud implements Comparable<Stud>
{
	int rollno,marks;
	String name;
	
	public Stud(int rollno, String name ,int marks)
	{
		super();
		this.rollno = rollno;
		this.marks = marks;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Stud [rollno=" + rollno + ", marks=" + marks + ", name=" + name + "]";
	}
	
	public int compareTo(Stud s)
	{
		// A compareTo must return 0 for equal values. The old "a > b ? 1 : -1" never did, which breaks the
		// Comparable contract and can make Collections.sort throw "Comparison method violates its general contract".
		return Integer.compare(name.length(), s.name.length());
	}
	
}

public class ComparableInterfaceDemo 
{
	public static void main(String[] args)
	{

		List<Stud> studs = new ArrayList<>();
		studs.add(new Stud(23, "Mahesh",55));
		studs.add(new Stud(24, "Sony",64));
		studs.add(new Stud(25, "Larry",25));
		studs.add(new Stud(26, "Joseph",36));
		
		studs.sort(Comparator.comparingInt((Stud s) -> s.marks)); // sort by marks, lowest first
		
		for(Stud s : studs)
		{
			System.out.println(s);
		}
		
	}
}
