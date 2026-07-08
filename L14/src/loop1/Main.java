package loop1;

import java.util.Scanner;

public class Main {
	public static Scanner sc = new Scanner(System.in);
	
	private static String name;
	private static int age;
	private static double gpa;
	private static double curveAmount;
	private static double curvedGpa;
	private static boolean b;
	
	public static void main(String[] args) {
		while(true) {
			// getName
			getName();
		
			// getAge
			getAge();
		
			// getGpa
			getGpa();
		
			// getCurveAmount
			getCurveAmount();
		
			// calculate curvedGpa
			curveGpa(gpa, curveAmount);
			
			onDeansList(curvedGpa);
		
			// displayResults in a Table
			displayResults(name, age, gpa, curvedGpa, curveAmount, b);
		}
	}
	
	public static String getName() {
		System.out.println("Enter name: ");
		name = sc.nextLine();
		return name;
	}
	
	public static int getAge() {
		System.out.println("Enter age: ");
		age = sc.nextInt();
		return age;
	}
	
	public static double getGpa() {
		System.out.println("Enter GPA: ");
		gpa = sc.nextDouble();
		
		if (gpa > 4.0) {
			gpa = 4.0;
		}
		
		return gpa;
	}
	
	public static double getCurveAmount() {
		System.out.println("Enter curve amount: ");
		curveAmount = sc.nextDouble();
		return curveAmount;
	}
	
	public static double curveGpa(double originalGpa, double curveAmount) {
		curvedGpa = originalGpa + curveAmount;
		
		if (curvedGpa > 4.0) {
			curvedGpa = 4.0;
		}
		
		if(curvedGpa < 0.0) {
			curvedGpa = 0;
		}
		
		return curvedGpa;
	}
	
	public static boolean onDeansList(double gpa) {
		if (gpa >= 3.5) {
			return true;
		} else {
			return false;
		}
	}
	
	public static String displayDeansList(String name, boolean b) {
		if(b = true) {
			return "Student " + name + " is on the Dean's List.";
			}
		return "Student " + name + " is not on the Dean's List.";
	}
	
	public static void displayResults(String name, int age, double gpa, double curvedGpa, double curveAmount, boolean b) {
		System.out.println("==============================================================");
		System.out.printf("%-10s | %10s | %10s | %10s | %10s%n", "Name", "Age", "GPA", "Curved GPA", "Curve Amt");
		System.out.printf("%-10s | %10d | %10.1f | %10.1f | %10.1f%n", name, age, gpa, curvedGpa, curveAmount);
		System.out.println(displayDeansList(name, b));
		System.out.println("==============================================================\n");
		sc.nextLine();
	}

}