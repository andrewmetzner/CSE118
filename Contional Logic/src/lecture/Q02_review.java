package lecture;

import java.util.Scanner;

public class Q02_review {

	public static void main(String[] args) {
		int age = getAge();
		categorize(age);
	}
	
	private static void categorize(int age) {
		String c;
		if(age < 13) {
			c = "Child";
		} else if(age <= 17) {
			c = "Teen";
		} else if(age <= 64) {
			c = "Adult";
		} else {
			c = "Senior";
		}
		System.out.println(c);
	}

	private static int getAge() {
		Scanner scanner = new Scanner(System.in); // CTRL-SHIFT-O to get import scanner
		System.out.print("Enter your age: ");
		return scanner.nextInt();
	}
	
}
