package recursionForNumberPrograms;

import java.util.Scanner;

public class SumOfDigtsInANumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int result=sum(n);
		System.out.println("Sum of "+n+" is: "+result);
		sc.close();
	}
	
	public static int sum(int n)
	{
		if((n/10)>0)
			return (n%10)+sum(n/10);
		return n;
	}
}
