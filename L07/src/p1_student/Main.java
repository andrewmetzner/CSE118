// referred to by lecturer/prof as L04

package p1_student;

public class Main {

	public static void main(String[] args) {
		String s = new String("Hi");
		
		Student s1 = new Student();
		// System.out.println(s1.name); // null
		// System.out.println(s1.gpa); // null
		// if gpa not given, then default is 0.0 for double
		s1.setName("Jose");
		s1.setGPA(3.5);
		System.out.println(s1.getName());
		System.out.println(s1.getGPA());
		
		Student s2 = new Student();
		s2.setName("Maria");
		s2.setGPA(4.0);
		System.out.println(s2.getName());
		System.out.println(s2.getGPA());
		
		// you do not have to use methods, you could set variables like s1.name = "John"; or s1.gpa = 3.4;
	}

}
