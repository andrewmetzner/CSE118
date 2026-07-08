package home;

import java.util.Random;
import java.util.Scanner;

public class q06 {

	public static void main(String[] args) {
		Random rand = new Random();
		int r = rand.nextInt(1, 11);
		int n = getNumber();
		
		guessNum(r, n);
	}
	
	private static void guessNum(int random, int num) {
		while(num != random) {
			System.out.println("Wrong number! Try again");
			num = getNumber();
		}
		System.out.println("Correct number!");
	}
	
	private static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter number:");
		return sc.nextInt();
	}

}
