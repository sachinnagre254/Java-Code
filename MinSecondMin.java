// Min,Second Min 

import java.util.*;
public class MinSecondMin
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
		int min=Integer.MAX_VALUE;
		int smin=Integer.MAX_VALUE;
		int tmin=Integer.MAX_VALUE;
		for(int i=0; i<b.length; i++)
		{
			if(b[i]<min)
			{
				min=b[i];
			}
		}
		for(int i=0; i<b.length; i++)
		{
			if(b[i]<smin && b[i]!=min )
			{
				smin=b[i];
			}
		}
		for(int i=0; i<b.length; i++)
		{
			if(b[i]<tmin && b[i]!=smin && b[i]!=min )
			{
				tmin=b[i];
			}
		}
		System.out.println("Min element is : "+min);
		System.out.println("sMin element is : "+smin);
	    System.out.println("tMin element is : "+tmin);
	}
}
		