package home;

import java.util.Scanner;

public class Q02_Age_Category {

	public static void main(String[] args) {
		while(true) {
			int age = getAge();
			System.out.println(categorize(age));
		}
	}
	
	public static String categorize(int age) {
		return age < 13 ? "Child" : age >= 13 && age <= 17 ? "Teen" : age >= 18 && age <= 64 ? "Adult" : "Senior";
	}
	
	public static int getAge() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age: ");
		return sc.nextInt();
	}
}
