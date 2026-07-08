package lecture20;

public class While {

	public static void main(String[] args) {
		// q1 : output is 012
		
//		int i = 0;
		
//		while(i < 3) {
//			System.out.print(i);
//			i++;
//		}
		
		
		// infinite loop
//		while(i < 3) {
//			System.out.println(i);
//		}
		
		// a while loop only stops if the condition is false
		
		
		// here is a while loop that directly has condition as true, and infinite loops
		// usually we prefer a condition other than true
//		while(true) {
//			System.out.println(i);
//		}
//		
		// q2 : the condition is checked before each iteration
		
		

//		int i = 12; 
		
		// infinite loop
		// number continues to be 10
//		while(i > 10) {
//			System.out.println(i);
//			i++;
//		}
		
		// prints twice
//		while(i > 10) {
//			System.out.println(i);
//			i--;
//		}
		
		// q3: a while loop can run infinite if the condition remains true, and the condition is not altered from true
		
		// q4: while-loop can be used when we don't know # of iterations 
		
		// q5: the while loop won't execute at all if t he condition is false at start. NO ITERATION (do not confuse w/ output)
		
		// practice by hand
		int i = 10;
		
//		while(i >= 1) {
//			System.out.println(i);
//			i--;
//		}
		
		// breaks at 5, to stop the loop
//		while(i >= 1) {
//			if (i == 5) {
//				break;
//			}
//			System.out.println(i);
//			i--;
//		}
		
		// when i is 5, you run 5, skip iteration, continue a new iteration
		
		// infinite loop of skipping
//		while(i >= 1) {
//			if (i == 5) {
//				continue;
//			}
//			System.out.println(i);
//			i--;
//		}
		
//		//correct
//		while(i >= 1) {
//			i--;
//			if (i == 5) {
//				continue; // skip 5
//			}
//			System.out.println(i);
//		}
//		
//		//correct
		while(i >= 1) {
			i--;
			if (i == 5) {
				continue; // skip 6
			}
			System.out.println(i+1);
		}
		
 		
	}

}
