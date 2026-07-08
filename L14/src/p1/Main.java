package p1;

import java.util.Scanner;

public class Main {
	public static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		// getName
		String name = getName();
	
		// getAge
		int age = getAge();
	
		// getGpa
		double gpa = getGpa();
	
		// getCurveAmount
		double curveAmount = getCurveAmount();
		
		// calculate curvedGpa
		double curvedGpa = curveGpa(gpa, curveAmount);
		
		// displayResults in a Table
		displayResults(name, age, gpa, curvedGpa, curveAmount);
	}
	
	public static String getName() {
		System.out.println("Enter name: ");
		return sc.nextLine();
	}
	
	public static int getAge() {
		System.out.println("Enter age: ");
		return sc.nextInt();
	}
	
	public static double getGpa() {
		System.out.println("Enter GPA: ");
		return sc.nextDouble();
	}
	
	public static double getCurveAmount() {
		System.out.println("Enter curve amount: ");
		return sc.nextDouble();
	}
	
	public static double curveGpa(double originalGpa, double curveAmount) {
		return originalGpa + curveAmount;
	}
	
	public static void displayResults(String name, int age, double gpa, double curvedGpa, double curveAmount) {
		System.out.printf("%-10s | %10s | %10s | %10s | %10s%n", "Name", "Age", "GPA", "Curved GPA", "Curve Amt");
		System.out.printf("%-10s | %10d | %10.1f | %10.1f | %10.1f", name, age, gpa, curvedGpa, curveAmount);
	}

}