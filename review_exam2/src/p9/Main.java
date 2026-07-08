// q9
// create a class
// methods and fields
// methods are processes  or behaviors
// fields are used to store data 
// to change data, rely on methods, such as setters, getters
// instance objects belong to object
// static fields and method belong to class, do not need an object to be created to be ran
// Constructors do not return data type, used to create objects
// getters retrieve data in fields
// setters change data in fields

// toString method overrides the memory address String when you print an object
// toString is a String return data type
// String toString

package p9;

public class Main {

	public static void main(String[] args) {
		Movie m1 = new Movie("GodFather", "Crime", 200);
		System.out.println(m1);
		System.out.println("Is it a long movie? " + m1.isLongMovie());
		
		Movie m2 = new Movie("Good Fellas", "Crime", 148);
		System.out.println(m2);
		System.out.println("Is it a long movie? " + m2.isLongMovie());
		
		Movie m3 = new Movie("GodFather"); // default value for String is null and default value for primitive type is 0
		m3.setDurationInMinutes(300); // using the setter, now we can change things
		System.out.println(m3);
		System.out.println("Is it a long movie? " + m3.isLongMovie()); // false because durationInMinutes is 0
	}

}
