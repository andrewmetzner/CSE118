package home;

import java.util.Scanner;

public class q14 {

	public static void main(String[] args) {
		String s = getStr();
		int count = 0;
		boolean inWord = false;
		
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) != ' ') {
				if (!inWord) {
					count++;
					inWord = true;
				}
			} else { // this else is in the if not space block, so if the letter is a space, it sets inWord back to false to be ready to check words.
				inWord = false;
			}
		}
		
		System.out.println("Word count: " + count);
	}
	
	private static String getStr() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("[Write a Sentence] ");
		return scanner.nextLine();
	}

}
