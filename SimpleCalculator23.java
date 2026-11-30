// Create a Simple  Calculator...

import java.util.*;
public class SimpleCalculator23
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int choice ;
		do
		{
			System.out.println("1.Addition");
			System.out.println("2.Substraction");
			System.out.println("3.Multiplication");
			System.out.println("4.Division");
			System.out.println("5.Exit");
			
			System.out.println("Enter the choice:");
			choice = sc.nextInt();
		
			
			switch(choice)
			{
				case 1:
				{
					System.out.println("Enter the first number:");
			         int no1=sc.nextInt();
			
                   System.out.println("Enter the second number:");
		        	int no2=sc.nextInt();
					System.out.println("Addition is : " + (no1+no2));
				  break;
				}
				case 2:
				{
					System.out.println("Enter the first number:");
			        int no1=sc.nextInt();
			
			        System.out.println("Enter the second number:");
			        int no2=sc.nextInt();
					System.out.println("Substraction is : " + (no1-no2));
				  break;
				}
				case 3:
				{
					System.out.println("Enter the first number:");
			         int no1=sc.nextInt();
			
		        	System.out.println("Enter the second number:");
		        	int no2=sc.nextInt();
					System.out.println("Multiplication is : " + (no1*no2));
				  break;
				}
				case 4:
				{
					System.out.println("Enter the first number:");
			        int no1=sc.nextInt();
			
		        	System.out.println("Enter the second number:");
		        	int no2=sc.nextInt();
					System.out.println("Division is : " + (no1/no2));
				  break;
				}
				case 5:
				{
					System.out.println("Exit successfully...");
					break;
				}
				default:
				System.out.println("Wrong choice !!!");
			}
			
		}
		while(choice!=5);
	}
}