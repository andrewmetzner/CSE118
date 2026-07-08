package p5;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		    5. Check if a Number is in a Range
			Write a method inRange(int number) that returns true if the number is between 10 and 100 inclusive.
			Signature: public static boolean inRange(int number)
		 */
		
		System.out.println(inRange(1));
		System.out.println(inRange(10));
		System.out.println(inRange(50));
		System.out.println(inRange(100));
		System.out.println(inRange(101));
		
	}
	
	public static boolean inRange(int number) {
		return number >= 10 & number <= 100;
	}
	
}
