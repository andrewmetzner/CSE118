package p2;

public class Dog {
	// two kinds of fields: instance or static
	
	// instance : copied over to object, means object gets these variables
	// each object is an instantiation of class, which includes its instance fields
	
	// static : stays with the class ONLY, does not pass with each object, one copy of breed
	// 
	
	private String name; // instance field or variable
	private double weight; // instance field or variable
	private static String breed = "Golden"; // static variable
//	private static final String BREED = "Golden"; // static final, value cannot be changed, highest security
	
	// static String breed = "golden" is similar to Math.PI, which has hard coded value of pi value
	// [when initializing/assigning variable to "Golden", makes it hard coded into the class
		
//  	START constructors
	
		public Dog(String name, double weight) {
			// purpose of parameters is to pass data from outside method to the method
			this.name = name;
			this.weight = weight;
		    //breed = "Golden"; // commented out due to initialized static variable outside constructor method
		}
		
		// overloaded constructors use different parameters, to have the same parameters would create compiler error
		public Dog() {
			this.name = "Max";
			this.weight = 10.0;
		}
		
		public Dog(double weight, String name) {
			this.weight = weight;
			this.name = name;
		}
		
//		END constructors
		
//		START getters - instance methods
		
		public String getName() {
			return name;
		}
		
		public double getWeight() {
			return weight;
		}
		
		public static String getBreed() {
			return breed;
		}
		
//		END getters
		
//		START setters
		
		/*
		public void setData(String name, double weight) {
			this.name = name;
			this.weight = weight;
		}
		*/
		
		public void setName(String name) {
			this.name = name;
		}
		
		public void setWeight(double weight) {
			this.weight = weight;
		}
		
		public static void setBreed(String breed) { // parameter was String dogsBreed
			//breed = dogsBreed;
			Dog.breed = breed;
			// do not use this because this deals with the instance of the class, static is not instance, it is just the class, so use class name
		}
//		END setters

		@Override
		// toString() method
		public String toString() {
			return "[" + name + ", " + weight + "]";
		}
		
		public void feed(int foodAmount) {
			weight += (double) foodAmount / 10;
			// if you multiple foodAMount by 1.0, result is now double
			// if you divide by 10.0, result is double
			// you can also do casting using (double)
		}
 		
		public void printData() {
			System.out.println("Name: " + name + "/nWeight: " + weight);
//			System.out.printf("Name: %s %nWeight: %.2f", name, weight);
		}
}
