package p3;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// q2
		
		// input
//		int numBooks = getNumberOfItems("books"); // prompt user for data
//		int numMags = getNumberOfItems("magazines");
		
		int numBooks = 50; // hard coded data - provide data directly without ask user, useful for test your program
		int numMags = 10;
		
		// process
		int totalPages = calculateTotalPages(numBooks, numMags);
		
		// output
		showResult(totalPages);
	}
	
	
	
	private static void showResult(int totalPages) {
		System.out.println("The total number of pages is: " + totalPages + ".");
		
	}



	private static int calculateTotalPages(int numBooks, int numMags) {
		return numBooks * 300 + numMags * 40;
	}

	private static int getNumberOfItems(String string) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the number of " + string + " you've read this year? ");
		return scanner.nextInt();
	}

}
