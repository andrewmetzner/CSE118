package lecture;

import java.util.Scanner;

public class Q01_review {

	public static void main(String[] args) {
		int score = getScore();
		passOrFail(score);
	}

	private static void passOrFail(int score) {
		if(score >= 60) {
			System.out.println("You passed.");
		} else {
			System.out.println("You failed.");
		}
	}

	private static int getScore() {
		Scanner scanner = new Scanner(System.in); // CTRL-SHIFT-O to get import scanner
		System.out.print("Enter your test score: ");
		return scanner.nextInt();
	}
	
	

}
