/*
 # Queue = It is the linear data structure which is follow the first in first out (FIFO) formate.
 
 Queue – All Operations
1. INSERT – Add an element to the queue.
2. DELETE – Remove an element from the queue.
3. PEEK – Display the front element.
4. DISPLAY – Display all elements.
5. EXIT – Exit the program.

// By Using LinkedList (Collection)
*/

import java.util.*;
public class QueueCode24
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		Queue<Integer> q = new LinkedList<>();
		
		int choice;
		do
		{
			System.out.println("1.INSERT");
			System.out.println("2.DELETE");
            System.out.println("3.PEEK");
            System.out.println("4.DISPLAY");
            System.out.println("5.EXIT");			
			
			System.out.println("Enter the your choice:");
			choice=sc.nextInt();
			
			switch(choice)
			{
				case 1:
				{
					System.out.println("Enter the value for add :");
					int value=sc.nextInt();
					q.add(value);
					System.out.println(value +" inserted successfully...");
					break;
				}
				case 2:
				{
					if(q.isEmpty())
					{
						System.out.println("Queue is empty");
					}
					else
					{
						int val = q.remove();
						System.out.println(val+" deleted successfully...");
					}
					break;
				}
				case 3:
				{
					  if(q.isEmpty())
					{
						System.out.println("Queue is empty");
					}
					else
					{
						System.out.println("Top element is:"+ q.peek());
					}
					break;
				}
				case 4:
				{
					 if(q.isEmpty())
					{
						System.out.println("Queue is empty");
					}
					else
					{
						for(Integer i:q)
						{
							System.out.println(i);
						}
					}
					break;
				}
				case 5:
				{
					System.out.println("Exit sucessfully...");
				break;
				}
				default:
				System.out.println("Wrong choice !!!");
			}
		}
		while(choice!=5);
	}
}