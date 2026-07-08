package p1_student;

public class Student {
	private String name;
	private double gpa;
	
	public Student(String name, double gpa) {
		this.name = name;
		this.gpa = gpa;
	}
	
	public Student() {
		name = "Joe";
		gpa = 4.0;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}
	
	public double getGpa() {
		return gpa;
	}
	
	public String getStudent() {
		return "[Student Name] " + name + " / [Gpa] " + gpa;
	}
	
	public String toString() {
		// return "Value as string: " + gpa; // anything in "" + gpa
		return String.valueOf(gpa); // this actually will make gpa into String
	}
	
}
