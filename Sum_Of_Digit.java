//3.Java Program to add digits in a number
package com.example;
import java.util.*;
public class Sum_Of_Digit
{
	public static void main(String[] args)
	{
		int number;
		System.out.println("Enter the number :");
		Scanner sc=new Scanner(System.in);
		number = sc.nextInt();
		
		int sum=0;
		while(number > 0)
		{
			int last = number % 10;
			number =number / 10;
			sum= sum + last;
		}
		System.out.println("Sum of all digits :"+sum);
	}
}
