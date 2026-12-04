/*
Question 6: Find the Length of a String Without Using length()
Input:

Hello

Output:

Length of the string = 5
*/

import java.util.*;
public class FindLength30
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string = " );
		String str=sc.nextLine();
//       String str="Hello";  // direct input.
//        int count = str.length();  // with inbuilt function.
		int count=0;
		for(int i=0; i<str.length(); i++)
		{
			count++; // without inbuilt function.
		}
		System.out.print("Length of the string = " + count);
	}
}