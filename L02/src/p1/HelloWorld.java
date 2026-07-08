package p1;

// class header
// public: access modifier, every program can access class
// no public: default access: package access (limits class access to the package)
// For example: HiWorld.java (also in p1) can access it if no public access modifier
// private: only this local class can access
public class HelloWorld {
	// main method stub (header)
	// method serves as the starting point for the JVM to begin running
	public static void main(String[] args) {
		// anything in closed quotes is a String, collection of characters such as a, A, ., !, ?, 1, 2
//		System.out.println("hi");
		// integers
//		System.out.println(123 + 7);
		// doubles
//		System.out.println(3.5 + 0.5);
		// if you close integers or doubles into quotes, you will get that exact information as a string or "picture"
		// if you don't use println and use print instead, you will get hi1304.0 as output
//		System.out.println("Bye");
		// printf is for table 
		// ["columns: %%% 3 columns, %10s - 10 chars wide string, (%10S makes all strings uppercase)
		// %10d - decimal/integer",
		// %10.2f - floating, for decimal (.2f for 2 decimal places)
		// %n - next line
		// "name", age, gpa]
		System.out.printf("%10S%10S%10S%n", "Name", "Age", "GPA");
		System.out.println("-----------------------------------------------------");
		System.out.printf("%10s%10d%10.2f%n", "Joey", 18, 4.0);
		System.out.printf("%10s%10d%10.2f%n", "Suzy", 19, 3.5);
		System.out.println("-----------------------------------------------------");
		
	}
}