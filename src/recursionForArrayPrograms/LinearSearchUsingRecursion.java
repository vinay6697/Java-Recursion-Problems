package recursionForArrayPrograms;

import java.util.Scanner;

public class LinearSearchUsingRecursion {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] ar=ArrayOperations.readArray();
		System.out.println("Enter the element to search");
		int target=sc.nextInt();
		int index=isLinear(ar,target,0);
		if(index==-1)
			System.out.println(target+" not found");
		else
			System.out.println(target+" found at index: "+index);
		sc.close();
	}
	
	public static int isLinear(int[] ar,int target,int index)
	{
		if(index==ar.length)
			return -1;
		
		if(target==ar[index])
			return index;
		else
			return isLinear(ar,target,index+1);
	}
}
