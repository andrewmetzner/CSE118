package lecture21;

import java.util.Scanner;

public class q11 {

	public static void main(String[] args) {
//		for (int i = 0; i < 5; i++) {
		while(true) {
			int n = getNumber();
			if(n == -1) {
				break; //exit using -1
				// figure out new break input that isn't -1
			}
			
			if (n < 1) {
				System.out.println("TRY AGAIN! enter a positive integer...");
				continue;
			}
			
			System.out.println(isPrime(n));
			System.out.println("---");
		
		}
	}
	
	private static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number: ");
		return sc.nextInt();
	}

	private static boolean isPrime(int n) {
		for(int i = 2; i < n; i++) {
			if(n % i == 0) {
				return false;
			}
		}
		return true;
	}

}
