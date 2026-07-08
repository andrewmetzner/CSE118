package q9;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double x;
		double y;
		double product;
		
		System.out.print("Enter first number: ");
		x = sc.nextDouble();
		System.out.print("Enter second number: ");
		y = sc.nextDouble();
		
		product = x * y;
//		System.out.printf("%s%.2f", "Product: ", product);
		System.out.printf("Product: %.2f", product);
	}

}
