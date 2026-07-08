package p6;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		String day = getDay();
		printResult(day);
	}
	
	private static void printResult(String day) {
		if(day.equals("monday")
			|| day.equals("tuesday")
			|| day.equals("wednesday")
			|| day.equals("thursday")
			|| day.equals("friday")) {
			System.out.println("Weekday");
		} else if(day.equals("saturday") || day.equals("sunday")) {
			System.out.println("Weekend");
		} else {
			System.out.println("Invalid. No such day.");
		}
	}
	
	private static String getDay() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a day: ");
		return sc.nextLine().toLowerCase();
	}
	
}
