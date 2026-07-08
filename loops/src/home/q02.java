package home;

import java.util.Scanner;

public class q02 {

	public static void main(String[] args) {
		int n = getNumber();
		
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= 10; j++) {
				System.out.print(i + " * " + j + " == " + i * j + "\n");
			}
			System.out.println();
		}
		
	}
	
	private static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		return sc.nextInt();
	}

}
