/*
// By using return.

Question 53: Write a function that accepts an integer N and prints numbers from 1 to N.

Description: Function receives value of N. Use a loop inside the function. Print numbers one by one.
INPUT:
N: 5

OUTPUT:
1 2 3 4 5

EXPLANATION:
The function receives parameter N=5. Use a for loop from i=1 to i<=N. In each iteration, print i. Loop executes 5 times printing 1, 2, 3, 4, 5 sequentially. Method signature: void printNumbers(int N) { for(int i=1; i<=N; i++) System.out.print(i+" "); }
*/

import java.util.*;
public class PrintNumberWithReturnFunction52
{
	static String printNo(int no)
	{
		String res=" ";
		for(int i=0; i<=no; i++)
		{
			res=res+i+" ";
		}
		return res;
	}
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int no=sc.nextInt();
		System.out.print(printNo(n));
	}
}
		