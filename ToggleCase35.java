/*
Question 11. Write a Java program to convert the given string into toggle case.

Input:

Hello Java

Output:

hELLO jAVA
*/

import java.util.*;
public class ToggleCase35
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string:");
		String str = sc.nextLine();
		
		String res="";
		for(int i=0; i<str.length(); i++)
		{
			char ch=str.charAt(i);
			if(ch>='A' && ch<='Z')
			{
				ch = (char) (ch+32);
			}
			else if(ch>='a' && ch<='z')
			{
				ch = (char) (ch-32);
			}
			res=res+ch;
		}
	      System.out.println(res);
	}
}