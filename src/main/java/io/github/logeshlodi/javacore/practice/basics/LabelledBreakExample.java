package io.github.logeshlodi.javacore.practice.basics;

public class LabelledBreakExample  
{ 
    public static void main(String[] args) 
    { 
    loop1: 
    for (int i = 0; i < 5; i++) 
     { 
        for (int j = 0; j < 5; j++)  
        { 
            if (i == 3) 
                break loop1; 
            System.out.println("i = " + i + " j = " + j); 
        } 
    } 
   } 
} 