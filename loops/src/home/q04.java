package home;

import java.util.Scanner;

public class q04 {

	public static void main(String[] args) {
		int n = getNumber();
		System.out.println(reverse(n));
	}
	
	private static int reverse(int n) {
		String s = String.valueOf(n);
		String accumulator = "";
		
		int i = 0;
		
		while(i < s.length()) {
			//System.out.println(accumulator + " = " + s.charAt(i) + " + " + accumulator);
			accumulator = s.charAt(i) + accumulator;
			//System.out.println("Now accumulated: " + accumulator);
			i++;
		}
		
		return Integer.parseInt(accumulator);
	}

	private static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter number: " );
		return sc.nextInt();
	}
}
