package p3;

public class Main {
	
	public static void main(String[] args) {
		Dog myDog = new Dog();
		myDog.breed = "Lab";
		myDog.bark();
		System.out.println("The breed of my dog is: " + myDog.breed);
		
		Dog d2 = new Dog();
		d2.breed = "Husky";
		System.out.println("The breed of my dog is: " + d2.breed);
	}
}
