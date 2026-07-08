package home;

import java.util.Scanner;

public class Q08_Char_type {

	public static void main(String[] args) {
		while (true) {
			char c = getChar();
			System.out.println(detector(c));
		}
	}
	
	public static String detector(char c) {
		return Character.isDigit(c) ? "Digit" : Character.isLetter(c) ? "Letter" : "Symbol";
	}
	
	public static char getChar() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter a character: ");
		return scanner.next().charAt(0);
	}
	
}
