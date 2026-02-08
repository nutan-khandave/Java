//7.Java Program to reverse the string 
package com.example;
import java.util.*;
public class Reverse_String 
{
	public static void main(String[] args) 
	{
		//String str="abc";
		//String reverse="";
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string :");
		String str=sc.nextLine();
		String reverse="";
		char ch;
		
		for(int i=0;i<str.length();i++)
		{
			ch=str.charAt(i);
			reverse=ch+reverse;
		}
		System.out.println("Reverse string is :"+reverse);
	}
}
