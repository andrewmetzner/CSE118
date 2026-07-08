package home;

import java.util.Scanner;

public class Q05_Two_conditions {
	
	public static void main(String[] args) {
		while (true) {
			int n = getNum();
			System.out.println(validateNum(n));
		}
	}
	
	public static String validateNum(int num) {
		return (num % 2 == 0) && (num >= 10) && (num <= 100) ? "Valid" : "Invalid";
	}
	
	public static int getNum() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number: ");
		return scanner.nextInt();
	}
	
}
