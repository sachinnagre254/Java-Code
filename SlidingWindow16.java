/*
Fixed Size K (Sliding Window)

Question:
Given an array arr and an integer k, find the maximum sum of any subarray of size k.

Example:
Input: arr = [2, 1, 5, 1, 3, 2], k = 3
Output: 9
*/

import java.util.Scanner;
public class SlidingWindow16
{
	public static void main(String []args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of array = ");
		int size = sc.nextInt();
		int a[]=new int [size];
		int sum=0;
		int max=0;
		
//     int a[]=new int [5];		
      System.out.print("Enter the array elements = ");
	  for(int i=0; i<a.length; i++)
	  {
		  a[i]=sc.nextInt();
	  }
//   int a [] =new int []{1,2,3,4,5};
   
    System.out.print("Enter the k size = ");
	int k = sc.nextInt();
	
	 System.out.print("Enter the k size = ");
	int k = sc.nextInt();
	
	for(int i=0; i<k; i++)
	{
		sum = sum + a[i];
	}
	if(sum>max)
	{
		max=sum;
	}
	for(int i=k; i<a.length; i++)
	{
		sum = sum+a[i]-a[i-k];
	
	if(sum>max)
	{
		max=sum;
	}
	}
	System.out.print("Result = " + max);
	}
}
	
     	  