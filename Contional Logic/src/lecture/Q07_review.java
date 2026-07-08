package lecture;

import java.util.Scanner;

public class Q07_review {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = getSide("a");
		int b = getSide("b");
		int c = getSide("c");
		checkType(a, b, c);
		
		// Scalene 
		// a != b, b != c, c !=a
		
		// Isoceles
		// a = b
		
		// Equilateral
		// a = b = c
		
		// Invalid triangle
		// when one side is too long, and triangle cannot close it
		// sum of any two sides (A + B <= C) then its invalid, sum of two sides must be greater than the other side.
	}
	
	private static void checkType(int a, int b, int c) {
		// TODO Auto-generated method stub
		if(!isValidTriangle(a, b, c)) {
			System.out.println("Invalid triangle");
		} else if(a == b && a == c && b == c) {
			System.out.println("Equilateral");
		} else if(a == b || b == c || a == c) {
			System.out.println("Isoceles"); 
		} else {
			System.out.println("Scalene");
		}
	}
	
	private static boolean isInvalidTriangle(int a, int b, int c) {
		return a + b <= c || a + c <= b || b + c <= a;
	}
	
	private static boolean isValidTriangle(int a, int b, int c) {
		return !(a + b <= c || a + c <= b || b + c <= a);
	}

	private static int getSide(String flag) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter side " + flag + ": ");
		return scanner.nextInt();
	}

}
