package home;

import java.util.Scanner;

public class Q10_MonthDays_Checker {
	
	public static void main(String[] args) {
		while (true) {
			int month = getMonth();
			displayMonthDays(month);
		}
	}
	
	public static void displayMonthDays(int month) {
		switch(month) {
		case 1, 3, 5, 7, 8, 10, 12:
			System.out.println("31");
			break;
		case 4, 6, 9, 11:
			System.out.println("30");
			break;
		case 2:
			System.out.println("28 or 29");
			break;
		default:
			System.out.println("Invalid. There are only 12 months in a year.");
		}
	}
	
	public static int getMonth() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a month: ");
		return sc.nextInt();
	}
	
}
