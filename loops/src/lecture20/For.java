package lecture20;

public class For {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		for(int i = 0; i < 3; i++) {
//			System.out.print(i);
//		}
		
		// q1. prints 012
		//     prints 3 times,
		//     at 2, it updates and then the loop checks and 
		//     sees that i is now 3 and 3 < 3 is not true so the loop ends
		
		// q2. initialization is only executed ONCE, 
		// 	   condition is CHECKED EVERY TIME BEFORE ITERATION, 
		//     update is executed EVERY TIME after each iteration
		
	
//		for(int i = 1; i <= 5; i++) {
//			System.out.println(i);
//		}
		// q3. 5 times, 
		//     starts at 1,ends at 5,
		//     1,2,3,4,5 is 5 times
		
		
		// q4. what happens if the loop condition is false at the beginning?
		// loop is ended, nothing run, no need to update
		
//		for(int i = 2; i <= 10; i++) {
//			if (i % 2 == 0) {
//				System.out.println(i);
//			}
//		}
//		
//		
//		
//		for (int x = 2; x <= 10; x +=2) {
//			System.out.println(x);
//		}
		
		// nothing prints.
//		for (int i = 2; i == 10; i++) {
//			System.out.println(i);
//		}
		
		// nothing prints.
//		for (int i = 2; i > 10; i++) {
//			System.out.println(i);
//		}
		
		
		// Nested loops - multiplication table
		
		for (int i = 1; i < 10; i++) {
			
//			if (i == 4) {
//			 //skips i at 4
//				continue;
//			}
			for (int j = 1; j < 9; j++) {
				
//				if (j == 4) {
//				// this will break j so it stops after 3, do not print 4 onward
//					break;
//				}
				System.out.println(i + " x " + j + " = " + (i * j) + "\t");
			}
		}
		
	}

}
