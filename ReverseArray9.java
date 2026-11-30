// Reverse Array
import java.util.*;
public class ReverseArray9
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of elements:");
		int no = sc.nextInt();
		
		int a[]=new int[no];
		System.out.println("Enter the elements :");
		for(int i=0; i<no; i++)
		{
			a[i]=sc.nextInt();
		}
		int l=0;
		int r=a.length-1;
		while(l<r)
		{
			int temp=a[l];
			a[l]=a[r];
			a[r]=temp;
			l++;
			r--;
		}
		for(int i=0; i<a.length; i++)
		{
			System.out.print(a[i] + " ");
		}
	}
}
	