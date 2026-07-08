package home;

import java.util.Random;
import java.util.Scanner;

public class q08 {

	public static void main(String[] args) {
		Random rand = new Random();
		int r = rand.nextInt(1, 21);
		System.out.println(r);
		int n = 0;
		
		guessNum(r, n);
	}
	
	private static void guessNum(int random, int num) {
		do {
			num = getNumber();
			if (num != random) {
				System.out.println("Wrong number! Try again");
			}
		} while(num != random);
		System.out.println("Correct number!");
	}
	
	private static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.print("enter number: ");
		return sc.nextInt();
	}

}