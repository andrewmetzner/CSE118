package p4;

// write String name, String breed, and integer age
// write a method that sets values -- 1 only 
// write a method that gets values -- 1 only 
// write a meow() method

public class Cat {
	private String name;
	private String breed;
	private int age;
	
	void setValues(String name, String breed, int age) {
		this.name = name;
		this.breed = breed;
		this.age = age;
	}
	
	String getValues() {
		return "Name: " + name + " / Breed: " + breed + " / Age: " + age;
	}
	
}
