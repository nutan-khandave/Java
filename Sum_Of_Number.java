//1.java Program to find sum of Numbers Entered by user.
package com.example;
import java.util.*;

public class Sum_Of_Number 
{
	public static void main(String[] args)
	{
			int count ;
			System.out.println("Enter the count of numbers:");
			Scanner sc=new Scanner(System.in);
			count=sc.nextInt();
			
			int number,sum=0;
			System.out.println("Enter the numbers:");
			for(int i=0;i<count;i++)
			{
				number=sc.nextInt();
				sum=sum+number;
			}
			System.out.println("Sum of the numbers:"+sum);
	}
}
