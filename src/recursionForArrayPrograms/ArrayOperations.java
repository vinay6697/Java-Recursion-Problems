package recursionForArrayPrograms;

import java.util.Scanner;

public class ArrayOperations {
	// to read integer array
	public static int[] readArray() {
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size = sc.nextInt();
		int[] ar = new int[size];
		System.out.println("Enter the array elements");
		for (int i = 0; i < ar.length; i++) {
			ar[i] = sc.nextInt();
		}
		return ar;
	}

	// to print integer array
	public static void displayArray(int[] ar) {
		System.out.print("[");
		for (int i = 0; i < ar.length; i++) {
			System.out.print(ar[i]);
			if (i < ar.length - 1)
				System.out.print(",");
		}
		System.out.println("]");
	}

	public static char[] readCharArray() {
		@SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size = sc.nextInt();
		char[] ch = new char[size];
		for (int i = 0; i < ch.length; i++) {
			ch[i] = sc.next().charAt(0);
		}
		return ch;
	}

	public static void displayChar(char[] ch) {
		System.out.print("[");

		for (int i = 0; i < ch.length; i++) {
			System.out.print(ch);
			if (i < ch.length)
				System.out.print("," + " ");
		}
		System.out.print("]");
	}
}
