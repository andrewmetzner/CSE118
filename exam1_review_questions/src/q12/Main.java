package q12;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double x;
		double y;
		double z;
		double avg;
		
		System.out.print("Enter three numbers: ");
		x = sc.nextDouble();
		y = sc.nextDouble();
		z = sc.nextDouble();
		
		avg = (x + y + z) / 3.0;
		
		System.out.printf("%s%.2f", "Average: ", avg);
	}
	
}