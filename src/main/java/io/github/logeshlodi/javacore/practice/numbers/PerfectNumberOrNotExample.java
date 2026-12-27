package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;
public class PerfectNumberOrNotExample

{
    public static void main(String[] args) 
    {
        int number, sum = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter any integer you want to check:");
        number = scanner.nextInt();
        for(int i = 1; i < number; i++)
        {
            if(number % i == 0)
            {
                sum = sum + i;
            }
        }
        if(sum == number)
        {
            System.out.println("Given number is Perfect");
        }
        else
        {
            System.out.println("Given number is not Perfect");
        }    
    }
    int divisor(int x)
    {
       return x;
    }
}
