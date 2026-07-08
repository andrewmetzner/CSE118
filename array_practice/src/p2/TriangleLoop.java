package p2;

import java.util.Scanner;

public class TriangleLoop {

	public static void main(String[] args) {
		int input = getNum();
		char in = getChar();
//		
//		for(int i = 1; i < input; i++) {
//			for(int j = 0; j < i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
		for (int i = 1; i <= input; i++) {
		    for (int j = input; j > i; j--) {
		        System.out.print(" ");
		    }
		    System.out.print("/");
		    for (int k = 1; k <= (2 * i - 1); k++) {
		        System.out.print(in);
		    }
		    System.out.print("\\");
		    System.out.println();
		}
		
	}

	private static char getChar() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter char: ");
		return sc.nextLine().charAt(0);
	}

	private static int getNum() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter num: ");
		return sc.nextInt();
	}

}
