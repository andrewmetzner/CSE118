package p5;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Animal dog = new Animal();
		dog.setValues("Dog", "Woof", 15);
		
		System.out.println(dog.getValues());
		dog.sound();
		
		Animal cat = new Animal();
		cat.setValues("cat", "Meow", 16);
		
		System.out.println(cat.getValues());
		cat.sound();
		
		Animal africanGray = new Animal();
		africanGray.setValues("African Gray", "Hello!", 81);
		
		System.out.println(africanGray.getValues());
		africanGray.sound();
		
		System.out.print("\nYou reply to your African Gray saying: ");
		String newSound = sc.nextLine();
		
		africanGray.setValues("African Gray", newSound, 81);
		System.out.println("\nYour African gray has learned to say something new!");
		africanGray.sound();
	}

}
