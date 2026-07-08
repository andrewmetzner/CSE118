package p10;

public class Main {

	public static void main(String[] args) {

		/*
 * 10. Print Number Description
Write a method describeNumber(int n) that prints:
- "Negative" if n < 0
- "Zero" if n == 0
- "Positive Even" if n > 0 and even
- "Positive Odd" if n > 0 and odd
Signature: public static void describeNumber(int n)
		 */
		System.out.println("\n::: describe :::\n");
		describeNumber(-2);
		describeNumber(0);
		describeNumber(2);
		describeNumber(3);
		
		System.out.println("\n::: describe2 :::\n");
		describeNumber2(-2);
		describeNumber2(-3);
		describeNumber2(0);
		describeNumber2(6);
		describeNumber2(5);
		
	}
	
	public static void describeNumber(int n) {
		if(n < 0) {
			System.out.println("Negative");
		} else if(n == 0) {
			System.out.println("Zero");
		} else if(n > 0) {
			if(n % 2 == 0) {
				System.out.println("Positive Even");
			} else {
				System.out.println("Positive Odd");
			}
		}
	}
	
	public static void describeNumber2(int n) {
		if(n < 0) {
			if(n % 2 == 0) {
				System.out.println("Negative Even");
			} else {
				System.out.println("Negative Odd");
			}
		} else if(n > 0) {
			if(n % 2 == 0) {
				System.out.println("Positive Even");
			} else {
				System.out.println("Positive Odd");
			} 		
		} else if(n == 0) {
			System.out.println("Zero");
		}
	}

}
