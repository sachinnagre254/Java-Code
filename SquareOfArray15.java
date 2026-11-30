/*
 Write a program to find the square of each element in an array.
Input: [2, 3, 4, 5]
Output: [4, 9, 16, 25]
*/

import java.util.*;
public class SquareOfArray15
{
	public static void main(String[]args)
	{
		Scanner sachin = new Scanner(System.in);
		
		System.out.print("Enter the array size = ");
		int size=sachin.nextInt();
		
		int a[]=new int[size];
		
		System.out.print("Enter the array elements = " );
		for(int i=0; i<a.length; i++)
		{
			a[i]=sachin.nextInt();
		}
         for(int i=0; i<a.length; i++)
		 {
			 a[i]=a[i]*a[i];
		 }
		 for(int i=0; i<a.length; i++)
		{
			System.out.print(a[i] + " " );
			
		}
	}
}
		