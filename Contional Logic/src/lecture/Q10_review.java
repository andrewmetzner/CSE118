package lecture;

import java.util.Scanner;

public class Q10_review {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		int monthNumber = getMonthNumber();
		showDaysForTheMonth(monthNumber);
	}

	private static void showDaysForTheMonth(int n) {
//		if(n == 1 || n == 3 || n == 5 || n == 7 || n == 8 || n == 10 || n == 12) {
//			System.out.println("31 days");
//		} else if (n == 2) {
//			System.out.println("28 days");
//		} else if (n == 4 || n == 6 || n == 9 || n == 11) {
//			System.out.println("30 days");
//		} else {
//			System.out.println("No such month number");
//		}
		
//		String days = (n == 1 || n == 3 || n == 5 || n == 7 || n == 8 || n == 10 || n == 12) ? "31 days" : n == 2 ? "28 days" : n == 4 || n == 6 || n == 9 || n == 11 ? "30 days" : "No such month number";
//		System.out.println(days);
		
		String str = switch(n) {
		case 1, 3, 5, 7, 8, 10, 12 -> "31 days";
		case 4, 6, 9, 11 -> "30 days";
		case 2 -> "28 days";
		default -> "no such month number";
		};
		System.out.println(str);
	}

	private static int getMonthNumber() {
		System.out.println("Enter the number for the month: ");
		return scanner.nextInt();
	}
	
}
