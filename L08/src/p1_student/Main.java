package p1_student;

// this is referred by lecturer as L05
// Scanner was used an input by myself as we had to make our own class/methods and main

/* 
*	refer to p2 and p3 for how this was formatted in the lecture: 
*	this p1 is just me experimenting with using scanner class and calling methods from student 
*/

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// create objects Scanner and Student
		Scanner sc = new Scanner(System.in);
		Student s1 = new Student();
		Student s2 = new Student();
		Student s3 = new Student(); // test constructor
		Student s4 = new Student("Alan", 2.0);
		
		System.out.println("\nNEW CONSTRUCTOR");
		System.out.println("\nStudent 3 / s3 test");

		System.out.println("\nThe name is:\n" + s3.getName());
		System.out.println("\nGPA is:\n" + s3.getGpa());
		System.out.println("----------------------------------------");
		System.out.println("student 4, without using setters");
		System.out.println(s4.getName() + " " + s4.getGpa());
		System.out.println("----------------------------------------");
		
		// declare variables
		String inputName;
		double inputGpa;
		
		// CANNOT BE USED, VARIABLE IS PRIVATE -- 
		// s1.name = "Jose";
		// CANNOT BE USED, VARIABLE IS PRIVATE -- 
		// s1.gpa = 3.5;
		// s1 and s2 are not the name of the object, it is the variable address
		System.out.println("\nStudent 1\n");
		System.out.println("Enter your name:");
		inputName = sc.next();
		System.out.println("Enter your GPA:");
		inputGpa = sc.nextDouble();
		
		s1.setName(inputName);
		
		s1.setGpa(inputGpa);
		s1.curveGpa(0.2);
		
		System.out.println("\nThe name is:\n" + s1.getName());
		System.out.println("\nGPA is:\n" + s1.getGpa());
		
		System.out.println("\nStudent 2\n");
		System.out.println("Enter your name:");
		inputName = sc.next();
		System.out.println("Enter your GPA:");
		inputGpa = sc.nextDouble();
		
		s2.setName(inputName);
		
		s2.setGpa(inputGpa);
		s2.curveGpa(0.2);
		
		System.out.println("\nThe name is:\n" + s2.getName());
		System.out.println("\nGPA is:\n" + s2.getGpa());
		
	}

}