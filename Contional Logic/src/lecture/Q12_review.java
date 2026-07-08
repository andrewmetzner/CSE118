package lecture;

import java.util.Scanner;

public class Q12_review {
	
	static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		int n = getNumber();
		evaluateNumber(n);
	}

	private static void evaluateNumber(int n) {
		// TODO Auto-generated method stub
		if(n % 3 == 0 && n % 5 == 0) {
			System.out.println("Multiple of 3 and 5");
		} else if(n % 3 == 0) {
			System.out.println("Multiple of 3");
		} else if(n % 5 == 0) {
			System.out.println("Multiple of 5");
		} else {
			System.out.println("Neither");
		}
	}

	private static int getNumber() {
		// TODO Auto-generated method stub
		System.out.println("Enter number: ");
		return scanner.nextInt();
	}
	
	
}
