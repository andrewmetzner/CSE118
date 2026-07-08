package p1;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		int n1 = getScore(1);
		int n2 = getScore(2);
		int n3 = getScore(3);
		int n4 = getScore(4);
		int n5 = getScore(5);
		
		average(n1, n2, n3, n4, n5);
	}
	
	private static void average(int n1, int n2, int n3, int n4, int n5) {
		System.out.printf("Average: %.2f", (double)(n1 + n2 + n3 + n4 + n5) / 5);
	}
	
	private static int getScore(int i) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter score " + i + ": ");
		return sc.nextInt();
	}
}
