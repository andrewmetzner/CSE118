package n2;

public class Main {

	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student("James", 4.0, 2025);
		
		System.out.println(s1);
		System.out.println(s2);
		
		s1.setName();
		s1.setGPA();
		s1.setYear();
		System.out.println(s1);
		s1.curveGPA();
		System.out.println(s1);
		
	}

}
