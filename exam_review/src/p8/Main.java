package p8;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		DrivingCost output = new DrivingCost();
		double inputMpg = sc.nextDouble();
		double inputDpg = sc.nextDouble();
		
		System.out.printf("%.2f %.2f %.2f", 
				output.drivingCost(inputMpg, inputDpg, 10.0), 
				output.drivingCost(inputMpg, inputDpg, 50.0), 
				output.drivingCost(inputMpg, inputDpg, 400.0));
		
	}

}
