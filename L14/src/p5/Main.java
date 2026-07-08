package p5;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		int score = getTestScore();
		String letterGrade = convert2LetterGrade(score);
		System.out.print("your test score is: " + letterGrade + " (" + score + ")");
	}
	
	public static String convert2LetterGrade(int score) {
		if(score >= 90) {
			return "A";
		}
		
		if(score >= 80) {
			return "B";
		}
		
		if(score >= 70) {
			return "C";
		}
		
		if(score >= 60) {
			return "D";
		}
		return "F";
	}
	
	
	// less efficient way of writing
	public static String inefficient_convert2LetterGrade(int score) {
		String lgrade;
		
		if(score >= 90) {
			lgrade = "A";
		}
		else if(score >= 80) {
			lgrade = "B";
		}
		else if(score >= 70) {
			lgrade = "C";
		}
		else if(score >= 60) {
			lgrade = "D";
		}
		else {
			lgrade = "F";
		}
		
		return lgrade;
		
	}
	
	public static int getTestScore() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter you test score: ");
		return scanner.nextInt();
	}

}
