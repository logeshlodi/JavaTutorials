package io.github.logeshlodi.javacore.practice.collections;


import java.util.*; 
  
public class TreeSetOfStringsExample 
{ 
    public static void main(String[] args) 
    { 
        TreeSet<String> treeSet = new TreeSet<>(); 
  
        treeSet.add("Geeks"); 
        treeSet.add("for"); 
        treeSet.add("Geeks"); 
        treeSet.add("GeeksforGeeks"); 
  
        for (String temp : treeSet) 
            System.out.println(temp + " "); 
  
        
    } 
} 

