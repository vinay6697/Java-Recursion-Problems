package recursionForNumberPrograms;

import java.util.Scanner;

public class ProductOfDigits {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int result=prod(n);
		System.out.println("product of "+n+" is: "+result);
		sc.close();
	}
	
	public static int prod(int n)
	{
		if((n/10)>0)
			return (n%10) *prod(n/10);
		return n;
	}

}
