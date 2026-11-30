/*
 Count frequency in array.
Input:
[1, 2, 2, 3, 1, 4, 2]

Output:
1 → 2
2 → 3
3 → 1
4 → 1
*/

import java.util.*;
public class CountFrequency19
 {
    public static void main(String[] args) 
	{

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size = ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.print("Enter array elements = ");
        for (int i = 0; i < n; i++)
			{
            a[i] = sc.nextInt();
           }

        for (int i = 0; i < n; i++) 
		{

            // check if element already appeared before
            int j;
            for (j = 0; j < i; j++)
				{
                if (a[i] == a[j])
					{
                    break;
                }
            }

            // if j != i, it means duplicate (already counted)
            if (j != i)
				{
                continue;
            }

            // count frequency
            int count = 0;
            for (int k = 0; k < n; k++) 
			{
                if (a[i] == a[k]) {
                    count++;
                }
            }

            System.out.println(a[i] + " -> " + count);
        }
    }
}