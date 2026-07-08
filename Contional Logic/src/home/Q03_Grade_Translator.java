package home;

import java.util.Scanner;

public class Q03_Grade_Translator {

	public static void main(String[] args) {
		while(true) {
			char letter = getGrade();
			letter = Character.toUpperCase(letter);
			gradeSwitch(letter);
			
		}
	}
	
	public static void gradeSwitch(char letterGrade) {
		switch(letterGrade) {
		case 'A':
			System.out.println("Excellent");
			break;
		case 'B':
			System.out.println("Good");
			break;
		case 'C':
			System.out.println("Average");
			break;
		case 'D':
			System.out.println("Needs Improvement");
			break;
		case 'F':
			System.out.println("Failing");
			break;
		default:
			System.out.println("Invalid grade");
			break;
		}
		
	}
	
	public static char getGrade() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a letter grade: ");
		return sc.next().charAt(0);
	}
	
}
