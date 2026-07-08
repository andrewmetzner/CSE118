package p2_student;

public class Main {

	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student("Harry", 3.9);
		
		System.out.println(s1);
		System.out.println(s1.toString());

		System.out.println(s2);
		System.out.println(s2.toString());
	}

}
