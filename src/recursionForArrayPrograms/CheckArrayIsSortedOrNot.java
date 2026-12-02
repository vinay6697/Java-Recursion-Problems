package recursionForArrayPrograms;

public class CheckArrayIsSortedOrNot {
	public static void main(String[] args) {
		int[] ar=ArrayOperations.readArray();
		if(isSorted(ar,1))
			System.out.println("Array is sorted");
		else
			System.out.println("Array is not sorted");
	}
	
	public static boolean isSorted(int[] ar,int index)
	{
		//base condition
		if(index==ar.length-1)
			return true;
		return ar[index] < ar[index+1] && isSorted(ar,index+1);
	}
}
