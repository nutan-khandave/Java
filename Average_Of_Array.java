//4.Java Program to compute sum and average of array elements.
package com.example;
import java.util.*;
public class Average_Of_Array 
{
	public static void main(String args[])
	{
	int array[]= {1,2,3,4,6};
	int length = array.length;
	int sum = 0 ;
	for(int i=0;i<length; i++)
	{
		sum=sum+array[i];
	}
	System.out.println("Sum of array elements are :"+sum);
	float average=(float)sum/length;
	System.out.println("Average of array elements are :"+ average );
	}
}
