package io.github.logeshlodi.javacore.lesson27_programs;

import java.util.Scanner;

public class PrimeNumberExample {
 
    public static void main(String[] args) {
        
        //create a scanner
        Scanner s = new Scanner(System.in);
        
        System.out.println("Input a number");
        
        //get the int value from the console
        int n = s.nextInt();
        
        //loop up to user input value
        for( int i = 2; i <= n ; i++){
            
            boolean isPrime = true;
            for( int j = 2; j <= i/2; j++){
                
                if(i % j == 0){
                    isPrime = false;
                    break;
                }
            }
            
            //print if it is a prime number
            if(isPrime)
                System.out.print(i + " ");
        }
        
        //close the scanner
        s.close();
    }
}