/*
 Array palindrome or not.
Input:
[1, 2, 3, 2, 1]

Output:
Palindrome Array
*/
import java.util.*;
public  class ArrayPalindrome20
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
		int l=0;
		int r=a.length-1;
		while(l<r)
		{
			if(a[l]!=a[r])
			{
				System.out.print("Not Palindrome Array");
				return;  // if condition true then end here program.
			}
			l++;
			r--;
		}
		System.out.print("Palindrome Array");
	
    }
}
