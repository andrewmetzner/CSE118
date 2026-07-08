package home;

import java.util.Scanner;

public class Q13_grade_percent_to_letter {

	public static void main(String[] args) {
		while(true) {
			int grade = getGrade();
			System.out.println(displayLetterGrade(grade));
		}
	}
	
	public static char displayLetterGrade(int grade) {
		return grade >= 90 ? 'A' : grade >= 80 ? 'B' : grade >= 70 ? 'C' : grade >= 60 ? 'D' : 'F';
	}
	
	public static int getGrade() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter grade: ");
		return sc.nextInt();
	}
}
