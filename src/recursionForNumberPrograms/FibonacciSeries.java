package recursionForNumberPrograms;

import java.util.Scanner;

public class FibonacciSeries {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		long n=sc.nextInt();
		long result=isFibo(n);
		System.out.println("The "+n+"th fibonacci number is:"+result);
		sc.close();
	}
	
	public static long isFibo(long n)
	{
		if(n<2)
			return n;
		return isFibo(n-1)+isFibo(n-2);
	}
}
