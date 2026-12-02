package recursionForNumberPrograms;

import java.util.Scanner;

public class PalindromeNumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		isPalindrome(n);
		sc.close();
	}
	
	public static void isPalindrome(int n)
	{
		if(n==sum(n,0))
			System.out.println("It is a palindrome number");
		else
			System.out.println("Not a palidrome number");
	}
	
	public static int sum(int n,int rev)
	{
		if(n>0)
		{
			rev=sum(n/10,rev*10+n%10);
		}
		
		return rev;
	}

}
