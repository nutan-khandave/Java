//6.Java Program to find Prime Number
package com.example;
import java.util.*;
public class Prime_Number
{
	public static void main(String args[])
	{
		int number;
		System.out.println("Enter the number :");
		Scanner sc= new Scanner(System.in);
		number= sc.nextInt();
		int flag=0;
		
		if(number == 0 || number==1)
		{
			System.out.println(number+" is not prime number.");
		}
		else
		{
			int middlenumber=number/2;
			for(int i=2;i<=middlenumber;i++)
			{
				if(number%i==0)
				{
					System.out.println(number+" is not prime number.");
					flag=1;
					break;
				}
			}
			if(flag==0)
			{
				System.out.println(number+" is prime number.");
			}
		}
	}
}
