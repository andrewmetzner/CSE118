package n6;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student("Harry", 4.0);
		System.out.println(s1.getGpa());
		s1.incrementGpa(0.10);
		System.out.println(s1.getGpa());
	}

}
