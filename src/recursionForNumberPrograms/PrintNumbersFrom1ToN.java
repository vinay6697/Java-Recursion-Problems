package recursionForNumberPrograms;

import java.util.Scanner;

public class PrintNumbersFrom1ToN {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		printNumbers(n);
		sc.close();
	}
	
	public static void printNumbers(int n)
	{
		if(n>1)
			printNumbers(n-1);
		System.out.println(n);
	}
}
