package class_review;

import java.util.Scanner;

public class Cast {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		
		System.out.println("Using two integers: " + n1 + " / " + n2);
		System.out.println("Integers lose their decimals: " + n1 / n2);
		System.out.println("This changes when Casting a double: " + (double) n1 / n2);
	}

}
