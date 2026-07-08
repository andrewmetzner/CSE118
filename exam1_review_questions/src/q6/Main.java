package q6;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double d;
		String s = "You entered: ";
		System.out.print("Enter a number: ");
		d = sc.nextDouble();
		System.out.printf("%s%.2f%n", s, d);
	}

}
