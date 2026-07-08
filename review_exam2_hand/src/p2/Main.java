package p2;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		int numBooks = getQuantity("books");
		int numMags = getQuantity("magazines");
		
		totalPages(numBooks, numMags);
	}
	
	private static void totalPages(int numBooks, int numMags) {
		int total = numBooks * 300 + numMags * 40;
		System.out.println("Total pages read this year: " + total);
	}
	
	private static int getQuantity(String flag) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter total " + flag + " read this year: ");
		return sc.nextInt();
	}

}
