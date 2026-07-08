package q15;

public class Person {
	private String name;
	private int age;
	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	void printDetails() {
		System.out.println("Person created: " + name + ", Age: " + age);
	}
}
