package recursionForArrayPrograms;

import java.util.Scanner;

public class BinarySearchUsingRecursion {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] ar=ArrayOperations.readArray();
		
		System.out.println("Enter the element to search");
		int target=sc.nextInt();
		
		int index=search(ar,target,0,ar.length-1);
		if(index==-1)
			System.out.println("target not found");
		else
			System.out.println("target found at index: "+index);
		sc.close();
	}
	
	public static int search(int[] ar,int target,int start,int end)
	{
		if(start>end)
			return -1;
		
		int mid=start+(end-start)/2;
		
		if(target==ar[mid])
			return mid;
		else if(target>ar[mid])
			return search(ar,target,mid+1,end);
		else
			return search(ar,target,start,mid-1);
	}
}
