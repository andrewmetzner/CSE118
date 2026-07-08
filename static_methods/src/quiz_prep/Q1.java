package quiz_prep;

public class Q1 {
	
	public static void main(String[] args) {
		System.out.println(isEven(4));
		System.out.println(isEven(7));
		
		System.out.println(isOdd(2));
		System.out.println(isOdd(3));
		
		System.out.println(greaterThan100(150));
		System.out.println(greaterThan100(99));
		
		System.out.println(areEqual(10, 10));
		System.out.println(areEqual(5, 8));
		
		System.out.println("1 " + isMultipleOf5(25));
		System.out.println("2 " + isMultipleOf5(12));

		System.out.println(isMultOf5(25));
		System.out.println(isMultOf5(6));
		
		System.out.println(isBetween1and10(0));
		System.out.println(isBetween1and10(11));
		System.out.println(isBetween1and10(1));
		System.out.println(isBetween1and10(5));
		System.out.println(isBetween1and10(10));
		System.out.println(isBetween1and10(15));
		
		
	}
	
	public static boolean isEven(int number) {
		return (number % 2 == 0) ? true : false;
	}
	
	public static boolean isOdd(int number) {
		//return !(number % 2 == 0) ? true : false; // also can be written as
		return (number % 2 != 0) ? true : false;
	}
	
	public static boolean greaterThan100(int number) {
		return (number > 100) ? true : false;
	}
	
	public static boolean areEqual(int a, int b) {
		return (a == b) ? true : false;
	}
	
	public static boolean isMultipleOf5(int num) {
		return (num % 5 == 0) ? true : false;
	}
	
	public static int isMultOf5(int num) {
		return (num % 5 == 0) ? num : 0;
	}
	
	public static boolean isBetween1and10(int num) {
		return (num >= 1 && num <= 10) ? true : false;
	}
	
}
