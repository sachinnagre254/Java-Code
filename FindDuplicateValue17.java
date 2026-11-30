/*
Find dublicate value in array.
Input:  [1, 2, 3, 2, 4, 5, 1]
Output: [1, 2]
*/

import java.util.*;
public  class FindDuplicateValue17
{
	public static void main (String[] args)
	{
		Scanner sachin = new Scanner (System.in);
		System.out.println("Enter array size = ");
		int size = sachin.nextInt();
		int a[]=new int [size];
		System.out.println("Enter the array elements = ");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sachin.nextInt();
		}
		System.out.print("Duplicate element = " );
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]==a[j])
				{
					System.out.print( a[i] + " ");
				}
			}
		}
	}
}