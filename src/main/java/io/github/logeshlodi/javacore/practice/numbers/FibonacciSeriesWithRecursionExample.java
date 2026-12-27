package io.github.logeshlodi.javacore.practice.numbers;

public class FibonacciSeriesWithRecursionExample
{  
 static int firstNumber=0,secondNumber=1,n3=0;    
 static void printFibonacci(int count)
{    
    if(count>0)
     {    
         n3 = firstNumber + secondNumber;    
         firstNumber = secondNumber;    
         secondNumber = n3;    
         System.out.print(" "+n3);   
         printFibonacci(count-1);    
     }    
 }    
 public static void main(String args[])
{    
  int count=10;    
  System.out.print(firstNumber+" "+secondNumber);
  //printing 0 and 1    
  printFibonacci(count-2);
 //n-2 because 2 numbers are already printed   
 }  
}  