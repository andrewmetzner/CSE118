package p12;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		char c = getChar();
		defineChar(c);
	}
	
	private static char getChar() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter character: ");
		return sc.nextLine().charAt(0);
	}
	
	private static void defineChar(char c) {
		if(Character.isWhitespace(c)) {
			System.out.println("White space");
		} else if(Character.isDigit(c)) {
			System.out.println("Digit");
		} else if(Character.isAlphabetic(c)) {
			System.out.println("Letter");
		} else {
			System.out.println("Symbol");
		}
	}

}
