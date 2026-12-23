package allCompletePrograms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

public class LinkedHashSetExample
{

	public static void main(String[] args)
	{
		List<String> ll=new ArrayList<>(Arrays.asList("papa","dada","kaka"));
		
		LinkedHashSet<String> lh=new LinkedHashSet<>(ll);
		lh.add("poka");
		System.out.println(lh);
		Iterator<String> itr=lh.iterator();
	}

}
