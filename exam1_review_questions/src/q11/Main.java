package q11;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String name;
		int age;
		
		System.out.print("Enter your name: ");
		name = sc.next();
		System.out.print("Enter your age: ");
		age = sc.nextInt();
//		System.out.printf("%s%s%d%s", name, " is ", age, " years old.");
		System.out.printf("%s is %d years old.", name, age);
	}

}
