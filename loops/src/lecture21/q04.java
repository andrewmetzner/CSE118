package lecture21;

public class q04 {

	public static void main(String[] args) {
		int n = 1234;
		System.out.println("Reverse 1 method result: " + reverse(n) + "\n");
		System.out.println("Reverse 2 method: " + reverse2(n));
	}
	
	private static int reverse2(int n) {
		int reverse = 0;
		
		while (n > 0) {
			reverse = reverse * 10 + n % 10; // get once digit
			n /= 10; // removes last digit as we go because of int, thus 1234 / 10 = 123 instead of 123.4
		}
		return reverse;
	}

	private static int reverse(int n) {
		String numStr = String.valueOf(n);
		String accumulator = "";
		
		int i = 0;
		
		while(i < numStr.length()) {
			System.out.println(accumulator + " = " + numStr.charAt(i) + " + " + accumulator);
			accumulator = numStr.charAt(i) + accumulator;
			System.out.println("Now accumulated: " + accumulator);
			i++;
		}
		
		return Integer.parseInt(accumulator);
	}
	
}
