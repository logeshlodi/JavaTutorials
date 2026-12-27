package io.github.logeshlodi.javacore.practice.collections;


import java.util.*; 
  
public class PriorityQueueExample 
{ 
    public static void main(String[] args) 
    { 
        PriorityQueue<Integer> queue = 
                            new PriorityQueue<>(); 
        queue.add(11); 
        queue.add(10); 
        queue.add(22); 
        queue.add(5); 
        queue.add(12); 
        queue.add(2); 
  
        while (queue.isEmpty() == false) 
            System.out.print(" "+queue.remove()); 
  
        
    } 
} 
