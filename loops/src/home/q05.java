package home;

import java.util.Scanner;

public class q05 {

	public static void main(String[] args) {
		int n = getNumber();
		
		sumOfEvenNumbers(n);
	}
	
	private static void sumOfEvenNumbers(int n) {
		int i = 0;
		int total = 0;
		
		while(i < n) {
			if(i % 2 == 0) {
				System.out.print("[EVEN NUM DETECTED] " + i + " [");
				System.out.println(total + " + " + i + " = " + (total + i) + "]");
				total += i;
			}
			i++;
		}
		System.out.println("Result: " + total);
	}
	
	private static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter number: ");
		return sc.nextInt();
	}
}
