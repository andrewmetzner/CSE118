package lecture21;

public class q01 {

	public static void main(String[] args) {
		int n = 10; // do not place negative, this loop not prepared for negatives
		
		System.out.println(factorial(n));
		System.out.println(sum(n));
		
	}

	private static int factorial(int n) {
		int product = 1;
		
		for (int i = n; i >= 2; i--) { // i-- is same as i = i - 1
//			System.out.println(product + " x " + i);
			product *= i;
		}
		return product;
	}

	private static int sum(int n) {
		int total = 0; // accumulator
		
		for(int i = 1; i <= n; i++) {
//			System.out.println(total + " + " + i); // debug/check
			total += i;
		}
		return total;
	}

}
