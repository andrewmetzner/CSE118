package lecture;

import java.util.Scanner;

public class Q05_review {
	
	public static void main(String[] args) {
		int number = getNumber();
		checkCondition(number);
	}
	
	
	
	private static void checkCondition(int number) {
		// TODO Auto-generated method stub
		if(number % 2 == 0 && number >= 10 && number <= 100) {
			System.out.println("Valid");
		} else {
			System.out.println("Invalid");
		}
	}



	private static int getNumber() {
		Scanner scanner = new Scanner(System.in); // CTRL-SHIFT-O to get import scanner
		System.out.print("Enter your number: ");
		return scanner.nextInt();
	}
	
}
