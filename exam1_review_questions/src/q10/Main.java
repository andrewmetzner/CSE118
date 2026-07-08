package q10;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double radius;
		double areaCircle;
		
		System.out.print("Enter radius: ");
		radius = sc.nextDouble();
		
		areaCircle = Math.PI * (radius * radius);
//		System.out.printf("%s%.2f", "Area of circle: ", areaCircle);
		System.out.printf("Area of circle: %.2f%n", areaCircle);
	}

}
