package p4;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * 4. Find the Sign of a Number
			Write a method printSign(int number) that prints "positive", "negative", or "zero" based on the input.
			Signature: public static void printSign(int number)
		 */
		printSign(0);
		printSign(1);
		printSign(0);
		printSign(2);
		printSign(0);
		printSign(21);
		printSign(0);
		printSign(30);
		
	}
	
	public static void printSign(int num) {
		if(num == 0) {
			System.out.println("zero");		
			
		} else {
		
			if(num % 2 == 0) {
				System.out.println("even");
				
			} else {
		
				if(num % 2 != 0) {
					System.out.println("odd");
					
				}
				
			}
			
		}	
		
	}

}
