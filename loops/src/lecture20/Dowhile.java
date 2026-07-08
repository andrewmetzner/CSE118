package lecture20;

public class Dowhile {

	public static void main(String[] args) {
		// q1 : do while checks its condition AFTER executing body
		
//		int i = 0;
//		
//		do {
//			System.out.println(i);
//			i++;
//		} while(i < 3);
//		
		// q2: OUTPUT is 012
		
		// q3: executes the body before checking, so even if false, you get one execution (in this case output of "test") before the loop ends
		
//		int i = 0;
//		
//		do {
//			System.out.println("test");
//			
//		} while(i > 0);
		
		// q4: can a do-while loop run infinitely? YES. as long as the while loop condition always true
		
		//infinite loop
		int i = 0;
		
		do {
			System.out.println("can this keep running?");
		} while(i == 0);
		
		
		// practice problem
//		int i = 0;
//		do {
//			System.out.println("hello");
//			i++;
//		} while(i < 5);
		
//		int i = 10;
//		do {
//			System.out.println("hello");
//			i--;
//		} while(i > 5);
//		
		
	}

}
