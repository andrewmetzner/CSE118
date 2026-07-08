package home;

import java.util.Scanner;

public class for1 {

	public static void main(String[] args) {
		int n = getNumber();
		
		for(int i = 1; i <= n; i++) {
			System.out.println(i);
		}
		
	}
	
	private static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		return sc.nextInt();
	}

}
