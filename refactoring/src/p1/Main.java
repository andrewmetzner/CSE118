package p1;

import java.util.Scanner;

public class Main {
	
	public static int getNumber(Scanner sc) {
		System.out.print("Enter int: ");
		return sc.nextInt();
	}

	public static double divide(int x, int y) {
		return (double) x / y;
	}

	public static void display(double x) {
		System.out.printf("%.1f", x);
	}
	
	public static void main(String[] args) {
		// instead of a line with print of enter input, int n1 = sc.nextInt(); ....
		Scanner scanner = new Scanner(System.in);

		int n1 = getNumber(scanner);
		int n2 = getNumber(scanner);
		
		double result = divide(n1, n2);
		display(result);
		
	}
	
}