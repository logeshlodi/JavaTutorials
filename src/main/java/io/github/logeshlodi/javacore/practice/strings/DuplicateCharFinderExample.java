package io.github.logeshlodi.javacore.practice.strings;

import java.util.HashMap;  
import java.util.Map;  
import java.util.Set;  
   
public class DuplicateCharFinderExample
{  
    public void findIt(String text)
    {  
        Map<Character, Integer> baseMap = new HashMap<Character, Integer>();  
        char[] charArray = text.toCharArray();  
        for (Character ch : charArray)
        {  
            if (baseMap.containsKey(ch)) 
            {  
                baseMap.put(ch, baseMap.get(ch) + 1);  
            } else
            {  
                baseMap.put(ch, 1);  
            }  
        }  
        Set<Character> keys = baseMap.keySet();  
        for (Character ch : keys) 
        {  
            if (baseMap.get(ch) > 1)
            {  
                System.out.println(ch + "  is " + baseMap.get(ch) + " times");  
            }  
        }  
    }  
   
    public static void main(String a[])
    {  
        DuplicateCharFinderExample dcf = new DuplicateCharFinderExample();  
        dcf.findIt("India is my country");  
    }  
}  