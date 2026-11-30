/*
# Bubble sort = Comapre adjecent element if it is greater then swap to the last.
Write a program to sort an array using bubble Sort algorithm in ascending order.
Input:
[64, 25, 12, 22, 11]
Output:
[11, 12, 22, 25, 64]
*/

import java.util.*;
public class BubbleSort14
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements:");
		int no =sc.nextInt();
		System.out.println("Enter the array elements :");
		int b[]=new int[no];
		for(int i=0; i<no; i++)
		{
			b[i]=sc.nextInt();
		}
		for(int i=0; i<b.length; i++)
		{
			for(int j=0; j<b.length-1-i; j++)
			{
				if(b[j]>b[j+1])
				{
					int temp=b[j];
					b[j]=b[j+1];
					b[j+1]=temp;
				}
			}
		}
		for(int i=0; i<b.length; i++)
		{
			System.out.print(b[i] + " ");
		}
	}
}