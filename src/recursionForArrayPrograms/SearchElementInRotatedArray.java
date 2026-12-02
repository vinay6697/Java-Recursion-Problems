package recursionForArrayPrograms;

import java.util.Scanner;

public class SearchElementInRotatedArray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] ar=ArrayOperations.readArray();
		System.out.println("Enter the element to be searched");
		int target=sc.nextInt();
		int index=search(ar,target,0,ar.length-1);
		if(index==-1)
			System.out.println(target+" not found");
		else
			System.out.println(target+" found at index: "+index);
		sc.close();
	}
	
	public static int search(int[] ar,int target,int s,int e)
	{
		if(s>e)
			return -1;
		
		int m=s+(e-s)/2;
		
		if(target==ar[m])
			return m;
		
		if(ar[s]<=ar[m])//if the first half of the array is sorted
		{
			if(target>=ar[s] && target<=ar[m])// if the target lies between the start and mid in the first half
				return search(ar,target,s,m-1);
			else
				return search(ar,target,m+1,e);// if the target lies between the mid and end in the second half
		}
		
		if(target>=ar[m] && target<=ar[e])
			return search(ar,target,m+1,e);
		else
			return search(ar,target,s,m-1);
		
	}

}
