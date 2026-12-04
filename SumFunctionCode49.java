/*
Question 51: Write a function that accepts two integers and prints their sum.

Description: Function takes two numbers as parameters. Calculates sum inside the function. Prints the result. No return type needed.
INPUT:
First Number: 10
Second Number: 20

OUTPUT:
Sum = 30

EXPLANATION:
The function receives two integer parameters a=10 and b=20. Inside function, sum = a + b = 10 + 20 = 30. The result is printed directly using System.out.println(). In Java, method signature would be: void addNumbers(int a, int b) { System.out.println("Sum = " + (a+b)); }
*/

import java.util.*;
public class SumFunctionCode49
{
		static void sum(int a,int b) // 1.function declaration...
		{
			int c = a+b;
			System.out.println("Addition is : "+c); // 2.function defination...
		}
			
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number : ");
		int a = sc.nextInt();
		
		System.out.println("Enter the second number : ");
		int b = sc.nextInt();
		sum(a,b);  // 3.function call...
	}
}
		