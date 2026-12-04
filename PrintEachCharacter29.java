/*
Question 5: Print Each Character of a String.
Input:

Programming

Output:

P
r
o
g
r
a
m
m
i
n
g
*/

import java.util.*;
public class PrintEachCharacter5
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string = " );
		String str=sc.nextLine();
		for(int i=0; i<str.length(); i++)
		{
			char ch = str.charAt(i);
			System.out.println(ch);
		}
	}
}