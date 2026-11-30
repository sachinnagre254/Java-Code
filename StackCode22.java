/*
  # Stack = Stack is a linear data structure which is follows last in first out (LIFO) formate.
  #  It includes push,pop,peek,display,etc operations.
  
  Perform = Push
            Pop 
			peek
			display
			exit
*/
import java.util.*;
public class StackCode22
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		Stack<Integer> s = new Stack<>();
		int choice;
		do
		{
			System.out.println("1.PUSH");
			System.out.println("2.POP");
			System.out.println("3.PEEK");
			System.out.println("4.DISPLAY");
			System.out.println("5.EXIT");
			
			System.out.println("Enter the choice:");
			choice=sc.nextInt();
			
			switch(choice)
			{
				case 1:
				{
					System.out.println("Enter the value for push:");
					int value=sc.nextInt();
					s.push(value);
					System.out.println(value + " inserted successfully...");
					break;
				}
				case 2:
				{
					if(s.isEmpty())
					{
						System.out.println("Stack is empty");
					}
					else
					{
					int val=s.pop();
					System.out.println(val+" deleted successfully...");
					}
				   break;
				}
				case 3:
				{
					if(s.isEmpty())
					{
						System.out.println("Stack is empty");
					}
					else
					{
						System.out.println("Top element is : "+s.peek());
					}
					break;
				}
				case 4:
				{
					if(s.isEmpty())
					{
						System.out.println("Stack is empty");
					}
					else
					{
						for(int i=s.size()-1; i>=0; i--)
						{
							System.out.println(s.get(i));
						}
					}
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
					