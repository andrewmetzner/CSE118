package class_review;

public class Logic1 {

	public static void main(String[] args) {
		int a = 5;
		int b = 10;
		int c = 15;
		int d = 0;
		
		System.out.println(test1(a, b, c, d));
		System.out.println(test1(5, 10, 15, 0));
		
	}
	
	public static boolean test1(int a, int b, int c, int d) {
		return (a < c) || !(b > a) && (d >= a);
	}
	
	/* Relational operators:
	  ==
	  !=
	  >= 
	  <=
	  >
	  <

	// Logical operators order:
	   !  - first
	   && - second
	   || - third
	*/
}
