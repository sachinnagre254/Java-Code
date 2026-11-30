/*
Write a program to search a given element in a sorted array using binary search algorithm

## Binary Search works only on sorted arrays.
## Binary search works by:

  #Dividing the array into half each time.
  #Comparing the middle element.
  #If mid not match with search key then search left or right side.
  
  Input:
Array = [10, 20, 30, 40, 50]
Search Key = 30
Output:
Found / Not Found
*/

import java.util.*;
public class BinarySearch12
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
		System.out.println("Enter the search key:");
		int skey=sc.nextInt();
		int mid;
		int l=0; 
		int r=a.length-1;
		boolean isFound=false;
		while(l<=r)
		{
			mid=(l+r)/2;
			if(a[mid]==skey)
			{
				isFound=true;
				break;
			}
			else if(a[mid]>skey)
			{
				r=mid-1;
			}
			else
			{
				l=mid+1;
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