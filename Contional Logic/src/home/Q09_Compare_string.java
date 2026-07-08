package home;

import java.util.Scanner;

public class Q09_Compare_string {

	public static void main(String[] args) {
		String x = getString();
		String y = getString();
		
		System.out.println(compareString(x, y));
	}
	
	public static String compareString(String s1, String s2) {
		return s1.equals(s2) ? "Equal" : "Not equal";
	}
	
	public static String getString() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		return sc.nextLine();
	}
	
}
