package recursionForNumberPrograms;

import java.util.Scanner;

public class FactorialOfANumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		long result=fact(n);
		System.out.println("Factorial of a "+n+" is: "+result);
		sc.close();
	}
	
	public static long fact(int n)
	{
		long result=0;
		if(n==0)
			return 1;
		result=n*fact(n-1);
	
		return result;
	}
}
