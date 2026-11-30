// Second Max

import java.util.*;
public class SecondMax8
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements :");
		int no = sc.nextInt();
		
		int b[]=new int[no];
		System.out.println("Enter the elements : ");
		for(int i=0; i<no; i++)
		{
			b[i]=sc.nextInt();
		}
		int max = Integer.MIN_VALUE;
		int smax = Integer.MIN_VALUE;
		int tmax = Integer.MIN_VALUE;
		for(int i=0; i<b.length; i++)
		{
			if(b[i]>max)
			{
				max=b[i];
			}
		}
		for(int i=0; i<b.length; i++)
		{
			if(b[i]>smax && max!=b[i])
			{
				smax=b[i];
			}
		}
		for(int i=0; i<b.length; i++)
		{
			if(b[i]>tmax && smax!=b[i] && max!=b[i])
			{
				tmax=b[i];
			}
		}
		System.out.println(max);
		System.out.println(smax);
		System.out.println(tmax);
	}
}
		
		