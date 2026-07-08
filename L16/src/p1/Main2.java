package p1;

import java.util.Scanner;

public class Main2 {

	public static void main(String[] args) {
		// like if- else if - else if - else
		while(true) {
			int n = getNumber();
			
			switch (n) {
				case 0:
					System.out.println("Sunday");
					break;
				case 1:
					System.out.println("Monday");
					break;
				case 2:
					System.out.println("Tuesday");
					break;
				case 3:
					System.out.println("Wednesday");
					break;
				case 4:
					System.out.println("Thursday");
					break;
				case 5:
					System.out.println("Friday");
					break;
				case 6:
					System.out.println("Saturday");
					break;
				default:
					System.out.println("Invalid num. Not a week num.");
			}
			
		}
		
	}
	
	public static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a num btwn 0 and 6: ");
		return sc.nextInt();
	}
	
}
