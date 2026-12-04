/*
Find the Second Largest Element
Given an ArrayList<Integer>, find the second largest unique element. If it does not exist, print an appropriate message.d
Example
Input:
[12, 45, 67, 45, 89, 89]
Output:
67
*/

import java.util.*;

public class SecondMaxCollection65
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<Integer>();

        System.out.print("Enter ArrayList size: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for(int i = 0; i < n; i++)
        {
            list.add(sc.nextInt());
        }

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        // First for loop - Find largest
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i) > largest)
            {
                largest = list.get(i);
            }
        }

        // Second for loop - Find second largest
        for(int i = 0; i < list.size(); i++)
        {
            int num = list.get(i);

            if(num < largest && num > second)
            {
                second = num;
            }
        }

        if(second == Integer.MIN_VALUE)
        {
            System.out.println("Second largest unique element does not exist");
        }
        else
        {
            System.out.println("Second Largest Element: " + second);
        }
    }
}