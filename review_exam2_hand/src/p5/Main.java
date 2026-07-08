package p5;

import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		double income = getIncome();
		int creditScore = getCreditScore();
		
		printResult(income, creditScore);
	}
	
	private static void printResult(double income, int creditScore) {
		if(income > 50000 && creditScore > 700) {
			System.out.println("Loan!");
		} else {
			System.out.println("You do not qualify for a loan!");
		}
	}
	
	private static double getIncome() {
		System.out.print("Enter your income: ");
		return sc.nextDouble();
	}
	
	private static int getCreditScore() {
		System.out.print("Enter your credit score: ");
		return sc.nextInt();
	}
	
}
