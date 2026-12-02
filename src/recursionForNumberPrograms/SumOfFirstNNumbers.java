package recursionForNumberPrograms;

import java.util.Scanner;

public class SumOfFirstNNumbers {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		long result=isSum(n);
		System.out.println("Sum of first "+n+" is: "+result);
		sc.close();
	}
	
	public static long isSum(int n)
	{
		long result=0;
		if(n==1)
			return 1;
		result=n+isSum(n-1);
	
		return result;
	}

}
