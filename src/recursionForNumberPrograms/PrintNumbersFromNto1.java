package recursionForNumberPrograms;

import java.util.Scanner;

public class PrintNumbersFromNto1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		printNumbers(n);
		sc.close();
	}
	
	public static void printNumbers(int n)
	{
		System.out.println(n);
			if(n>1)
				printNumbers(n-1);
		
			//2nd way
		if(n==0)
			return ;
		System.out.println(n);
		printNumbers(n-1);
	}
}
