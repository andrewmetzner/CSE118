package quiz_prep;

public class Q2 {

	public static void main(String [] args) {
		System.out.println(doubleNumber(5));
		System.out.println(doubleNumber(-3));
		
		System.out.println(differenceFrom100(120));
		System.out.println(differenceFrom100(80));
		
		System.out.println(maxOfTwo(10, 20));
		System.out.println(maxOfTwo(50, 25));
		
		System.out.println(sumOfThree(1, 2, 3));
		System.out.println(sumOfThree(-5, 10, 0));
		
		System.out.println(specialOperation(4));
		System.out.println(specialOperation(7));
	}
	
	public static int doubleNumber(int num) {
		return num * 2;
	}
	
	public static int differenceFrom100(int num) {
		//return -1 * (num - 100);
		return Math.abs(num -100);
	}
	
	public static int maxOfTwo(int a, int b) {
		return (a > b) ? a : b;
	}
	
	public static int sumOfThree(int a, int b, int c) {
		return a + b + c;
	}
	
	public static int specialOperation(int num) {
		return (num % 2 == 0) ? (num * 2) : (num + 3);
	}
	
}
