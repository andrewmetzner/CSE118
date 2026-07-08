package home;

import java.util.Scanner;

public class Q01_Test_Check {

	public static void main(String[] args) {
		while(true) {
			int n = getScore();
			System.out.println(checkPass(n));
		}
	}
	
	public static String checkPass(int score) {
		return score >= 60 ? "Pass" : "Fail";
	}
	
	public static int getScore() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter test score: ");
		return sc.nextInt();
	}
 	
}