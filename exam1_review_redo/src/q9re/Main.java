package q9re;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double a;
		double b;
		
		System.out.print("Enter the first number: ");
		a = sc.nextDouble();
		
		System.out.print("Enter the second number: ");
		b = sc.nextDouble();
		
		double product = a * b;
		System.out.printf("Product: %.2f", product);
	}

}
