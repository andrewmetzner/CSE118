package refactor;

import java.util.Scanner;

public class Q1 {

	public static void main(String[] args) {
		int x = getNumber();
		int y = getNumber();
		
		System.out.println(max(x, y));
		System.out.println(min(x, y));
	}
	
	public static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter int: ");
		return sc.nextInt();
	}
	
	public static int max(int x, int y) {
		return (x > y) ? x : y;
	}
	
	public static int min(int x, int y) {
		return (x < y) ? x : y;
	}
	
}
