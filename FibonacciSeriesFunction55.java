/*
Question 60: Write a function to print the Fibonacci series up to N terms.

Description: Pass number of terms to the function. Use loop to generate series. Print each term inside the function. No recursion and no return type.
Asked In Practice Assignment
INPUT:
Number of Terms: 6

OUTPUT:
0 1 1 2 3 5

EXPLANATION:
Fibonacci series starts with a=0, b=1. Each next term is sum of previous two. First term: 0. Second term: 1. Third term: 0+1=1. Fourth term: 1+1=2. Fifth term: 1+2=3. Sixth term: 2+3=5. Print in sequence: 0 1 1 2 3 5. Method: Use loop with two variables tracking previous two numbers, calculate next = prev1+prev2, update variables, print.
*/

import java.util.*;
public class FibonacciSeriesFunction55
{
	static void fibonacci(int no)
	{
		int a=0;
		int b=1;
		int c;
		for(int i=0; i<no; i++)
		{
		System.out.print(a+ " ");
		c=a+b;
		a=b;
		b=c;
		}
	}
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int no = sc.nextInt();
		
		fibonacci(no);
	}
}
	
		