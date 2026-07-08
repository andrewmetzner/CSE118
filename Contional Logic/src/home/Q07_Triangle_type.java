package home;

import java.util.Scanner;

public class Q07_Triangle_type {
	
	public static void main(String[] args) {
		int a = getSides();
		int b = getSides();
		int c = getSides();
		
		System.out.println(triangleType(a, b, c));
	}
	
	public static String triangleType(int a, int b, int c) {
		return (a == b && b == c && c == a) ? "Equilateral" : (a != b && b != c && c != a) ? "Scalene" : "Isosceles"; 
	}
	
	public static int getSides() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter side: ");
		return sc.nextInt();
	}
	
}