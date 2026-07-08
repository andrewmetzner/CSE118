package p1_student;

public class Student {
	// data fields
	
	private String name;
	private double gpa;
	// public is very dangerous, we do not want these to be accessed by all programs
	// with none, that is just package or default access, but even then we do not want that
	// private is most strict, and we want to use these variables for only this class
	
	// start methods here
	// methods with parameter(s)
	
	// A special method:
	// A constructor - used for creating objects
	// default construct is Student s1 = new Student();
	public Student() {
		name = "Jack";
		gpa = 4.0;
		// sets instance variables to this by default
	}
	
	public Student(String name, double gpa) {
		this.name = name;
		this.gpa = gpa;
		// sets instance variables to this by default
	}
	
	
	// curve GPA +double
	public void curveGpa(double curveAmount) {
		gpa = gpa + curveAmount;
	}
	
	// setter - setName, setGpa
	// getter - getName, getGpa
	
	void setName(String name) {
		// not name = name because then it just assigns the method parameters name to method parameters name
		// instance variables belong to the object, local variables belong to the method
		this.name = name;
	}
	
	String getName() {
		return name;
	}
	
	void setGpa(double gpa) {
		this.gpa = gpa;
	}
	
	double getGpa() {
		return gpa;
	}
	
}