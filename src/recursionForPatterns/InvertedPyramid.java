package recursionForPatterns;

import java.util.Scanner;

public class InvertedPyramid {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n=sc.nextInt();
		pyramid(n,1,1);
		sc.close();
	}
	
	public static void pyramid(int n,int i,int j)
	{
		if(i>n)
			return;
		if(j>2*n-1)
		{
			System.out.println();
			pyramid(n,i+1,1);
			return;
		}
		
		if(j>=i && i+j<=2*n)
			System.out.print("*"+" ");
		else
			System.out.print(" "+" ");
		
		pyramid(n,i,j+1);
	}

}
