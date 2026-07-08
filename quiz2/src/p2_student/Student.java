package p2_student;

public class Student {
	private String name;
	private double gpa;
	
	
	// over-loaded constructors
	public Student(String name, double gpa) {
		this.name = name;
		this.gpa = gpa;
	}
	
	public Student() {
		name = "Joe";
		gpa = 4.0;
	}
	
	/*  toString() is a build-in method for JAVA (from Object class), that will always give a new default string
	 *  What Happens If You Don't Override toString()?
	 *
	 	If you don't provide your own toString() method, Java uses the default one from the Object class, which looks like this:

			ClassName@MemoryAddress
			
			Example output for this program without toString() :
			p2_student.Student@5e57643e
			p2_student.Student@5e57643e
			p2_student.Student@1ad282e0
			p2_student.Student@1ad282e0
			
			
			This is not very useful, which is why it's a good practice to override toString() in your class to return meaningful information.
	 * 
	 */
	public String toString() {
//		return "Value as string: " + gpa; // anything in "" + gpa
		return name + " " + String.valueOf(gpa);
	}
}
