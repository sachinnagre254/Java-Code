//Question . Find max element from array

import java.util.*;
public class FindMaxArray7
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements:");
		int no =sc.nextInt();
		int a[]=new int[no];
		for(int i=0; i<no; i++)
		{
			a[i]=sc.nextInt();
		}
		int max=Integer.MIN_VALUE;
		for(int i=0; i<a.length; i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("Max is :"+max);
	}
}