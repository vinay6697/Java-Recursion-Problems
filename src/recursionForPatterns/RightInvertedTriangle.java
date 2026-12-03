package recursionForPatterns;

import java.util.Scanner;

public class RightInvertedTriangle {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);	
		System.out.println("Enter the value of n");
		int n=sc.nextInt();
		triangle(1,1,n);
		sc.close();
	}
	
	public static void triangle(int r,int c,int n)
	{
		if(r==0)
			return;
		if(r<=n)
		{
			if(r+c<=n+1)
			{
				System.out.print("*"+" ");
				triangle(r,c+1,n);
			}
			else
			{
				System.out.println();
				triangle(r+1,1,n);
			}
		}
	}
}
