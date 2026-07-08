package refactor;

public class Min_max {
	
	public static void main(String[] args) {
		System.out.println(min(6, 3));
		System.out.println(max(5, 3));
		
		System.out.println(minOfThree(-5, 3, 1));
		System.out.println(maxOfThree(200, 10, 100));
		
	}
	
	public static int minOfThree(int a, int b, int c) {
		return (min(min(a,b), c));
	}
	
	public static int maxOfThree(int a, int b, int c) {
		return (max(max(a,b), c));
	}
	
	public static int min(int a, int b) {
		return (a < b) ? a : b;
	}
	
	public static int max(int a, int b) {
		return (a > b) ? a : b;
	}
	
}
