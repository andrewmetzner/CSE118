package home;

import java.util.Scanner;

public class Q12 {

	public static void main(String[] args) {
		while(true) {
			int num = getNum();
			System.out.println(multiple(num));
		}
	}
	
	public static String multiple(int n) {
		return (n % 3 == 0) && (n % 5 == 0) ? "Multiple of both 3 and 5" : (n % 3 == 0) ? "Multiple of 3" : (n % 5 == 0) ? "Multiple of 5" : "Neither";
	}
	
	public static int getNum() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter num: ");
		return scanner.nextInt();
	}
	
}
