package p5;

import java.util.Scanner;

public class Main {
	private static Scanner scanner = new Scanner(System.in); // static field
	// if I create the scanner in a method or the main method, it is only visible in SCOPE to those methods
	// providing in the class makes this visible to the whole class
	
	public static void main(String[] args) {
		// q5
		
		// input
		double income = getIncome();
		int creditScore = getCreditScore();
		
		// process & output
		loanOrNoLoan(income, creditScore);
	}

	private static void loanOrNoLoan(double income, int creditScore) {
		if(income > 50000 && creditScore > 700) {
			System.out.println("Loan!");
		} else {
			System.out.println("No loan for you!");
		}
	}

	private static int getCreditScore() {
		System.out.print("Enter credit score: ");
		return scanner.nextInt();
	}

	private static double getIncome() {
		System.out.print("Enter income: ");
		return scanner.nextDouble();
	}

}
