package home;

import java.util.Scanner;

public class q01 {

	public static void main(String[] args) {
		int n = getNumber();
		int total = 0;
		
		for (int i = 1; i <= n; i++) {
			System.out.println(total + " + " + i + " = " + (total + i));
			total += i;
		}
		System.out.println(total);
	}
	
	private static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		return sc.nextInt();
	}

}
