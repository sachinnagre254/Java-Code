import java.util.*;
public class TernaryOperatorProgram2
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		String str = (a>b)?("A is greater"):("B is greater");
		System.out.println("Result is "+str);
	}
} 