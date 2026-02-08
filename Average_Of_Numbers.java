//2.java Program to find average of Numbers Entered by user.
package com.example;
import java.util.*;
public class Average_Of_Numbers 
{
	public static void main(String[] args) 
	{
		int count;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the count of numbers :");
		count=sc.nextInt();
		
		int number,sum=0;
		float average;
		System.out.println("Enter the Numbers:");
		for(int i=0;i<count;i++)
		{
			number=sc.nextInt();
			sum=sum+number;
		}
		System.out.println("Sum of the numbers:"+sum);
		average = sum / count;
		System.out.println("Average of the numbers:"+average);

	}
}
