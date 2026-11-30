/*
 Remove adjecent duplicate character in a string.

Input:
aabbcc

Output:
abc
*/

import java.util.*;
public class DeleteAdjecentDuplicate21
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string:");
		String str=sc.next();
		
		String res="";
		for(int i=0; i<str.length(); i++)
		{
			if(i==0 ||str.charAt(i)!=str.charAt(i-1))
			{
				res=res+str.charAt(i);
			}
		}
		System.out.print(res);
	}
}