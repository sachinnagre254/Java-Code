/*
 Write a program to search a given element in an array using linear search algorithm.

// linear search = compare search key with every element in array.

Input:
Array = [10, 20, 30, 40, 50]
Search Key = 30
Output:
Found / Not Found

 Linear Search
*/

import java.util.*;
public class LinearSearch11
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements :");
		int no =sc.nextInt();
		
		int a[] = new int[no];
		System.out.println("Enter the elements: ");
		for(int i=0; i<no; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter the search element:");
		int skey = sc.nextInt();
		
		boolean isFound=false;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]==skey)
			{
				isFound=true;
				break;
			}
			
		}
		if(isFound)
		{
			System.out.print("Element found");
		}
		else
			{
				System.out.print("Element not found");
			}
	}
}