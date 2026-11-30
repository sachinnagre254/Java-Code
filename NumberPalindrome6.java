// Check number is palindrome or not

import java.util.*;
public class NumberPalindrome6
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int no=sc.nextInt();
		int rev=0;
		int temp=no;
		while(no>0)
		{
			int rem=no%10;
			rev=rev*10+rem;
			no=no/10;
		}
		if(temp==rev)
		{
			System.out.print("Number is palindrome");
		}
		else
		{
		 System.out.print("Number is not palindrome");	
		}
	}
}