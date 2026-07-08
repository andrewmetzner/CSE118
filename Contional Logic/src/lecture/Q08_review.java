package lecture;

import java.util.Scanner;

public class Q08_review {
	
	public static void main(String[] args) {
		char ch = getCharacter();
		determineType(ch);
	}

	private static void determineType(char ch) {
		if(Character.isDigit(ch)) {
			System.out.println("It's a digit.");
		} else if(Character.isAlphabetic(ch)) {
			System.out.println("It's a letter.");
		} else {
			System.out.println("It's a symbol.");
		}
		
		// lookuptables.com ASCII table -- english letters
//		if(ch >= 97 && ch <= 122 || ch >=65 && ch <= 90) {
//			System.out.println("Letter.");
//		} else if (ch >= 48 && ch <= 57) {
//			System.out.println("Digit.");
//		} else {
//			System.out.println("Symbol.");
//		}
	}

	private static char getCharacter() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a character: ");
		return scanner.nextLine().charAt(0);
	}
	
	
	
}
