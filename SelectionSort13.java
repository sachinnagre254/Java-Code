/*
# Selection Sort = In this find first smaller element and then compare this element with each element of array.

 Write a program to sort an array using Selection Sort algorithm in ascending order.
Input:
[64, 25, 12, 22, 11]
Output:
[11, 12, 22, 25, 64]
*/

import java.util.*;
public class SelectionSort13
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the number of elements:");
		int no=sc.nextInt();
		System.out.println("Enter the elements in array:");
		
		int a[]=new int[no];
		for(int i=0; i<no; i++)
		{
			a[i]=sc.nextInt();
		}
		for(int i=0; i<a.length; i++)
		{
			int min=i;
			for(int j=i+1; j<a.length; j++)
			{
				if(a[j]<a[min])
				{
				  min=j;
				}
			}
          int temp=a[i];
          a[i]=a[min];
          a[min]=temp;
		}
        for(int i=0; i<a.length; i++)
        {
            System.out.print(a[i] +" ");
		}
	}
}	