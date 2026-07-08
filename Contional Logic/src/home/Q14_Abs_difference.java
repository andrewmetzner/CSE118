package home;

import java.util.Scanner;

public class Q14_Abs_difference {
	
	public static void main(String[] args) {
		int x = getNum();
		int y = getNum();
		
		System.out.println(absDifference(x, y));
	}
	
	public static int absDifference(int x, int y) {
		return Math.abs(x - y);
	}
	
	public static int getNum() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter integer: ");
		return sc.nextInt();
	}

}
