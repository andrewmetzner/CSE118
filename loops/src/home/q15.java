package home;

public class q15 {

	public static void main(String[] args) {
		
		// first loop
//		for (int row = 1; row <= 5; row++) {
//		    for (int col = 1; col <= row; col++) {
//		        System.out.print("*");
//		    }
//		    System.out.println();
//		}
		
		// different variables to show that row creates lines, col creates stars
//		for (int line = 1; line <= 5; line++) {
//			for (int star = 1; star <= line; star++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
		for (int row = 1; row <= 5; row++) {
		    for (int col = 1; col <= row; col++) {
		        if (col == row) {
		            break; // Exit inner loop when col equals row
		        }
		        if (col == 2) {
		            continue; // Skip printing when col is 2
		        }
		        System.out.print("*");
		    }
		    System.out.println();
		}
		
	}

}
