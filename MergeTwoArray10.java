// Merge two array

import java.util.*;
public class MergeTwoArray10
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements:");
		int no = sc.nextInt();
		
		int a[]=new int[no];
		System.out.println("Enter the first array elements :");
		for(int i=0; i<no; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println("Enter the number of elements:");
		int no1 = sc.nextInt();
		
		int b[]=new int[no1];
		System.out.println("Enter the second array elements :");
		for(int i=0; i<no1; i++)
		{
			b[i]=sc.nextInt();
		}
		int c[]=new int[a.length+b.length];
		int k=0;
		for(int i=0; i<a.length; i++)
		{
			c[k]=a[i];
			k++;
		}
			for(int i=0; i<b.length; i++)
		{
			c[k]=b[i];
			k++;
		}
			for(int i=0; i<c.length; i++)
		{
			System.out.println(c[i]);
		}
	}
}