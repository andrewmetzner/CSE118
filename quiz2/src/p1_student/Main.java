package p1_student;

public class Main {

	public static void main(String[] args) {
		Student s = new Student("Harry", 4.0);
		System.out.println(s.getName() + " " + s.getGpa());
		
		// test toString() method
		System.out.println("\ntoString() method");
		System.out.println(s.toString());
		
		Student s2 = new Student();
		s2.setName("Mary");
		s2.setGpa(3.34);
		
		System.out.println("using getName() method: " + s2.getName());
		System.out.println("using getGpa() method: " + s2.getGpa());
		System.out.println("using getStudent() method: " + s2.getStudent());
	}

}
