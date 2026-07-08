package lecture;

import java.util.Scanner;

public class Q09_review {
	
	static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
//		String s1 = getString();
//		String s2 = getString();
//		evaluateEquality(s1, s2);
		
		String str1 = "Hi";
		String str2 = "Hi";
		System.out.println(str1 == str2); // true, same memory address, same object
		
		str2 = new String("Hi");
		System.out.println(str1 == str2); // false, as new creates new object
		
		System.out.println(str1.equals(str2)); // true because this compares content, both are equal
		
		
	}
	
	private static String getString() {
		System.out.println("Enter a string: ");
		return scanner.nextLine();
	}

	static void evaluateEquality(String s1, String s2) {
//		if(s1.equalsIgnoreCase(s2)) { // hi is same as Hi
		if(s1.equals(s2)) {
			System.out.println("Equal.");
		} else {
			System.out.println("Not equal.");
		}
		
	}
	
}
