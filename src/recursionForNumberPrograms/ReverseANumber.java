package recursionForNumberPrograms;

import java.util.Scanner;

public class ReverseANumber {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int result=sum(n,0);
		System.out.println("reverse of "+n+" is: "+result);
		sc.close();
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
