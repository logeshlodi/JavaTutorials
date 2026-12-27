package io.github.logeshlodi.javacore.practice.numbers;

import java.util.Scanner;

public class SumOfAllDigitsExample
{
    public static void main(String args[])
    {
        int i, number, sum=0, num;
        Scanner scanner = new Scanner(System.in);
		
        System.out.print("How many Number You want to Enter to Add them ? ");
        number = scanner.nextInt();
		
        System.out.print("Enter " +number+ " numbers : ");
        for(i=0; i<number; i++)
        {
            num = scanner.nextInt();
            sum = sum + num;
        }
		
        System.out.print("Sum of all " +number+ " numbers is " +sum);
    }
}