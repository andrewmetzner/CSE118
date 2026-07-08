package lecture21;

import java.util.Scanner;

public class q06 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int validNum = 6;
		
//		while(true) {
//			System.out.print("enter a # btwn 1 and 10: ");
//			int n = sc.nextInt();
//			if (n == validNum) {
//				System.out.println("done");
//				break;
//			}
//			System.out.println("try again");
//		}
		
		int n = -1;
		while(n != validNum) {
			System.out.print("enter a # btwn 1 and 10: ");
			n = sc.nextInt();
		}
		
		// or even a do while could work
		
		
	}
	
	

}
