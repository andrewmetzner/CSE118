package p7;

import java.util.Scanner;

public class Char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* 7. Grade Letter Calculator
			  Write a method getLetterGrade(int score) that returns 'A', 'B', 'C', 'D', or 'F' based on the score.
		      Signature: public static char getLetterGrade(int score)
		*/
		
		// first I made a program to output whatever char value for each Letter grade
		while(true) {
			Scanner sc = new Scanner(System.in);
			char a = sc.next().charAt(0);
			
			System.out.println((int) a);
			
		}
		
		
	}

}
