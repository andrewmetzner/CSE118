package p1_student;

public class Student {
	// [data] Fields, instance fields
	// package access or default access for variables
	// public access is more generous - any program can access this
	// private access: only local class (Student) can access, most restrictive
	String name; // name of student object you are currently creating
	double gpa;
	// it is the fields containing the data for the object
	
	// method, use camelCase with verb set onto Name
	void setName(String name) { // PARAMETERS allow input for the fields, when you build method it is PARAMETERS, when you call method ARGUMENTS
		this.name = name; // aName is not a field. IT is a local variable instead
		// d0 not make your arguments name the same as fields UNLESS you are using this.name
	}
	
	void setGPA (double gpa) {
		this.gpa = gpa;
	}
	
	public String getName() {
		return name;
	}
	
	public double getGPA() {
		return gpa;
	}
}