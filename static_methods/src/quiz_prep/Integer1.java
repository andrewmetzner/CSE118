package quiz_prep;

public class Integer1 {

	public static void main(String[] args) {
		System.out.println(trueOrFalse(1));
		System.out.println(trueOrFalse(0));
		System.out.println(trueOrFalse(-2));
		System.out.println(trueOrFalse(2025));
		System.out.println();
		System.out.println(check(2025));
		System.out.println(check(2024));
		System.out.println();
		System.out.println(check2(2025));
		System.out.println(check2(-2024));
		System.out.println(check2(0));
		System.out.println();
		System.out.println(thresholdCheck(50));
		System.out.println(thresholdCheck(49));
		System.out.println(thresholdCheck(100));
		System.out.println(thresholdCheck(-2));
		System.out.println();
		System.out.println(checkDivisibleByThree(9));
		System.out.println(checkDivisibleByThree(-6));
		System.out.println(checkDivisibleByThree(2));
		System.out.println(checkDivisibleByThree(13));
		System.out.println();
		System.out.println(checkGreaterThanFive(9));
		System.out.println(checkGreaterThanFive(5));
		System.out.println(checkGreaterThanFive(2));
		System.out.println(checkGreaterThanFive(0));
		System.out.println();
		System.out.println(checkSum(9, 3));
		System.out.println(checkSum(-5, 3));
		System.out.println(checkSum(2, 4));
		
	}
	
	public static int trueOrFalse(int num) {
		return num > 0 ? 1 : 0;
	}
	
	public static int check(int num) {
		return (num % 2 == 0) ? 1 : 0;
	}
	
	
	public static int check2(int num) {
		return (num > 0) ? 1 : (num < 0) ? -1 : 0;
	}
	
	public static int thresholdCheck(int num) {
		return (num >= 50) ? 100 : 50;
	}
	
	public static int checkDivisibleByThree(int num) {
		return (num % 3 == 0) ? 1 : 0;
	}
	
	public static int checkGreaterThanFive(int num) {
		return (num > 5) ? 10 : 0;
	}
	
	public static int checkSum(int a, int b) {
		return (a + b) > 0 ? (a + b) : 0;
	}
	
}
