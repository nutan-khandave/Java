//5.Java Program to find sum of first n numbers.
package com.example;
import java.io.*;
public class Sum_Of_First_n_Number
{
	public static void main(String[] args) throws NumberFormatException, IOException
	{
		int n;
		System.out.println("Enter the number:");
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		n=Integer.parseInt(br.readLine());
		
		int sum=(n*(n+1))/2;
		System.out.println("Sum of first n numbers is :"+sum);
		
	}
}
