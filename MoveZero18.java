/*
Move zero from array.
Input:

[0, 0, 5, 2, 0, 7]

Output:

[5, 2, 7, 0, 0, 0]
*/

import java.util.*;
public  class MoveZero18
{
	public static void main (String[] args)
	{
		Scanner sachin = new Scanner (System.in);
		System.out.print("Enter array size = ");
		int size = sachin.nextInt();
		int a[]=new int [size];
		System.out.print("Enter the array elements = ");
		for(int i=0; i<a.length; i++)
		{
			a[i]=sachin.nextInt();
		}
		int k=0;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]!=0)
			{
				a[k]=a[i];
				k++;
			}
		}
		while(k<size)
		{
			a[k]=0;
			k++;
		}
		for(int i=0; i<a.length; i++)
		{
			System.out.print(a[i]+ " ");
		}
	}
}