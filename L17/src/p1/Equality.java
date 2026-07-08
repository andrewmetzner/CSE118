package p1;

public class Equality {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// primitive types
		char a = 'a';
		char b = 'a';
		System.out.println(a == b);
		int x = 5;
		int y = 5;
		System.out.println(x == y);
		
		// reference types
		// == compares address
		// .equals() compares CONTENT
		
		String s1 = "Hi";
		String s2 = "Bye"; // if I change this to Hi, there is only 1 string object
		System.out.println(s1 == s2); // false, because address is different
		s2 = "Hi";
		System.out.println(s1 == s2); // true, as these are the same address, same object
		
		s2 = new String("Hi"); // creates a new object, thus a new address
		System.out.println(s1 == s2); // false, because address is different
		
		System.out.println(s1.equals(s2)); // content comparison ... its true
		// equals compares equality
		// compareTo
		s1 = "Ih";
		s2 = "Ii";
		System.out.println(s1.compareTo(s2)); // review this for exam
		// 0 means if they are same
		// 1 when s2 is Gi, because Gi comes before Hi, 
		// 2 when s1 is Ii, because Gi comes 2 before Ii,
		// -1 when s1 is Aa and s2 is Ab, 
		// 32 - s1 =  a is bigger than  s2 = Ab because lowercase letters are bigger than uppercase letters
		// 48 - when s1 = a and s2 = 1... letters bigger than numbers
	}

}
