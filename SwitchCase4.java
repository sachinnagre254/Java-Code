import java.util.*;
public class SwitchCase4
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("1.Addition");
		System.out.println("2.Substraction");
		System.out.println("3.Multiplication");
		System.out.println("4.Division");
		System.out.println("Enter your choice");
		int choice = sc.nextInt();
		System.out.println("Enter the first number");
		int a = sc.nextInt();
		
		System.out.println("Enter the second number");
		int b = sc.nextInt();
		
		switch(choice)
		{
			case 1:
			System.out.println("Addition is : "+ (a+b));
			break;
			
			case 2:
			System.out.println("Substraction is : "+ (a-b));
			break;
			
			case 3:
			System.out.println("Multiplication is : "+ (a*b));
			break;
			
			case 4:
			System.out.println("Division is : "+ (a/b));
			break;
			
			default:
			System.out.println("Wrong choice !!!");
		}
	}
}
			
			
		
		