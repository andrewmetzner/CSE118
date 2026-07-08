package p2;

public class Main {
	
	// look at static for main method, means that this this method stays with the class
	// object does not get used
	
	// main method is a method after all, so this is just method header for no return with public and static value with parameters
	public static void main(String[] args) {
		Main main1 = new Main();
		Main main2 = new Main();
		
		// static variables have nothing to do with objects
		
		// cannot access breed because private, so use getBreed()
		System.out.println(Dog.getBreed());
		
		Dog.setBreed("Shiba");
		System.out.println(Dog.getBreed());
		
		Dog.setBreed("Husky");
		System.out.println(Dog.getBreed());
		
		Dog dog1 = new Dog();
		Dog dog2 = new Dog("Scooby", 20);
		Dog dog3 = new Dog(30, "Ruby");
		
		System.out.printf("%s, %s, %s %n", dog1, dog2, dog3);
		
		dog3.setName("Ruby");
		dog3.setWeight(100);
		System.out.println("Changed dog3: " + dog3.getName() + ", " + dog3.getWeight());
		
		System.out.printf("%s, %s, %s %n", dog1, dog2, dog3);
		
		dog3.feed(10);
		System.out.println("feed dog3: " + dog3.getWeight());
		dog3.feed(11);
		System.out.println("feed dog3: " + dog3.getWeight());
		
		
	}

}
