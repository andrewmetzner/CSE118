package p5;

// create an animal
// species of animal, sound of animal, life expectancy

public class Animal {
	private String species;
	private String sound;
	private int lifeExpectancy;
	
	void setValues(String species, String sound, int lifeExpectancy) {
		this.species = species;
		this.sound = sound;
		this.lifeExpectancy = lifeExpectancy;
	}
	
	String getValues() {
		return "[" + species + "] [" + sound + "] [" + lifeExpectancy + "]";
	}
	
	void sound() {
		System.out.println("Your " + species + ": " + sound + "!");
	}
}
