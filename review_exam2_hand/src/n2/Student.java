package n2;

import java.util.Scanner;

public class Student {
	Scanner sc = new Scanner(System.in);
	String name;
	double gpa;
	int year;
	double curveAmt = 0.10;
	boolean b;
	
	public Student() {
	}
	
	public Student(String name, double gpa, int year) {
		this.name = name;
		this.gpa = gpa;
		this.year = year;
	}
	
	public boolean isNewStudent() {
		return year > 2024;
	}
	
	public void curveGPA() {
		gpa += curveAmt;
	}
	
	public String toString() {
		return "name: " + name + " // gpa: " + String.format("%.2f", gpa) + " // year: " + year + " // New Student?: " + isNewStudent();
	}
	
	public String getName() {
		System.out.print("enter name: ");
		return sc.nextLine();
	}
	
	public void setName() {
		name = getName();
	}
	
	public double getGPA() {
		System.out.print("enter GPA: ");
		return sc.nextDouble();
	}
	
	public void setGPA() {
		gpa = getGPA();
	}
	
	public int getYear() {
		System.out.print("enter year: ");
		return sc.nextInt();
	}
	
	public void setYear() {
		year = getYear();
	}
}
