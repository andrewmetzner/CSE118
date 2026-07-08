package lecture;

import java.util.Scanner;

public class Q03_review {

	public static void main(String[] args) {
		char grade = getLetterGrade();
		translate(grade);
	}
	
	private static void translate(char grade) {
		String comment;
		switch(grade) {
		case 'A':
			comment = "Excellent";
			break;
		case 'B':
			comment = "Good";
			break;
		case 'C':
			comment = "Average";
			break;
		case 'D':
			comment = "Needs Improvement";
			break;
		case 'F':
			comment = "Failing";
			break;
		default:
			comment = "Invalid grade";
		}
		System.out.println(comment);
	}

	private static char getLetterGrade() {
		Scanner scanner = new Scanner(System.in); // CTRL-SHIFT-O to get import scanner
		System.out.print("Enter your grade: ");
		char grade = scanner.nextLine().toUpperCase().charAt(0); // use toUpperCase() here so you don't have to put it in main
		return grade;
	}

}
