package p1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// like if- else if - else if - else
		while(true) {
			int n = getNumber();
			convert(n);
			convert2(n);
		}
		
	}
	
	public static int getNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a num btwn 0 and 6: ");
		return sc.nextInt();
	}
	
	public static void convert(int n) {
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
	
	public static void convert2(int n) {
		switch (n) {
		case 1, 2, 3, 4, 5:
			System.out.println("Weekday");
			break;
		case 0, 6:
			System.out.println("Weekend");
			break;
		default:
			System.out.println("Invalid num. Not a week num.");
		}
	}
	
}