package lecture;

import java.util.Scanner;

public class Q14_review {

	static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		int n1 = getNumber();
		int n2 = getNumber();
		System.out.println(absDifference(n1, n2));
	}

	private static int absDifference(int n1, int n2) {
		return Math.abs(n1 - n2);
	}

	private static int getNumber() {
		System.out.print("enter number: ");
		return scanner.nextInt();
	}
	
	

}
